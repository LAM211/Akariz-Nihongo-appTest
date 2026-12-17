package com.example

import com.example.data.curriculum.ChapterRegistry
import com.example.data.curriculum.ErrorReportManager
import com.example.data.curriculum.KanjiExtrasRepository
import com.example.data.curriculum.KanjiFlashcardsRepository
import com.example.data.curriculum.PatchApplyResult
import com.example.data.curriculum.PatchManager
import com.example.data.local.AppThemeMode
import com.example.data.local.BugReportDao
import com.example.data.local.BugReportEntity
import com.example.data.local.ChapterPatchDao
import com.example.data.local.ChapterPatchEntity
import com.example.model.BookPart
import com.example.model.ChapterData
import com.example.model.JlptLevel
import com.example.model.KanjiGroupType
import com.example.util.FuriganaParser
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class CurriculumIntegrityTest {

    private class FakeChapterPatchDao : ChapterPatchDao {
        private val store = MutableStateFlow<Map<Int, ChapterPatchEntity>>(emptyMap())

        override fun observeAllPatches(): Flow<List<ChapterPatchEntity>> =
            store.map { it.values.sortedBy { p -> p.chapterNumber } }

        override suspend fun getPatch(chapterNumber: Int): ChapterPatchEntity? =
            store.value[chapterNumber]

        override suspend fun upsertPatch(patch: ChapterPatchEntity) {
            store.value = store.value.toMutableMap().apply { put(patch.chapterNumber, patch) }
        }

        override suspend fun deletePatch(chapterNumber: Int) {
            store.value = store.value.toMutableMap().apply { remove(chapterNumber) }
        }
    }

    private class FakeBugReportDao : BugReportDao {
        private val store = MutableStateFlow<List<BugReportEntity>>(emptyList())
        private var nextId = 1L

        override fun observeAllReports(): Flow<List<BugReportEntity>> = store

        override suspend fun insertReport(report: BugReportEntity): Long {
            val id = nextId++
            store.value = listOf(report.copy(id = id)) + store.value
            return id
        }

        override suspend fun deleteReport(id: Long) {
            store.value = store.value.filterNot { it.id == id }
        }

        override suspend fun clearAll() {
            store.value = emptyList()
        }
    }

    @Test
    fun all50ChaptersPresentAndComplete() {
        val chapters = ChapterRegistry.getAllBundledChapters()
        assertEquals("Expected all 50 chapters bundled", 50, chapters.size)
        assertEquals((1..50).toList(), chapters.map { it.chapterNumber })

        chapters.forEach { ch ->
            if (ch.chapterNumber <= 25) {
                assertEquals(BookPart.MINNA_I, ch.book)
                assertEquals(JlptLevel.N5, ch.jlptLevel)
            } else {
                assertEquals(BookPart.MINNA_II, ch.book)
                assertEquals(JlptLevel.N4, ch.jlptLevel)
            }
            assertTrue("Ch ${ch.chapterNumber} titleJp blank", ch.titleJp.isNotBlank())
            assertTrue("Ch ${ch.chapterNumber} titleMm blank", ch.titleMm.isNotBlank())
            assertTrue("Ch ${ch.chapterNumber} vocabulary empty", ch.vocabulary.isNotEmpty())
            assertTrue("Ch ${ch.chapterNumber} bunkei empty", ch.bunkei.isNotEmpty())
            assertTrue("Ch ${ch.chapterNumber} reibun empty", ch.reibun.isNotEmpty())
            assertTrue("Ch ${ch.chapterNumber} grammarPoints empty", ch.grammarPoints.isNotEmpty())
            assertTrue("Ch ${ch.chapterNumber} renshuuA empty", ch.renshuuA.isNotEmpty())
            assertTrue("Ch ${ch.chapterNumber} renshuuB empty", ch.renshuuB.isNotEmpty())
            assertTrue("Ch ${ch.chapterNumber} renshuuC empty", ch.renshuuC.isNotEmpty())
            assertTrue("Ch ${ch.chapterNumber} kaiwa lines empty", ch.kaiwa.lines.isNotEmpty())
            assertTrue("Ch ${ch.chapterNumber} mediaSlots empty", ch.mediaSlots.isNotEmpty())
        }
    }

    @Test
    fun furiganaParserHandlesAllChapterSentences() {
        val chapters = ChapterRegistry.getAllBundledChapters()
        chapters.forEach { ch ->
            val allRuby = buildList {
                ch.bunkei.forEach { add(it.jpRuby) }
                ch.reibun.forEach { add(it.jpRuby) }
                ch.grammarPoints.forEach { gp -> gp.examples.forEach { add(it.jpRuby) } }
                ch.kaiwa.lines.forEach { add(it.jpRuby) }
                ch.dokkai?.let { add(it.passageRuby) }
            }
            allRuby.forEach { raw ->
                val tokens = FuriganaParser.parse(raw)
                assertTrue("Ch ${ch.chapterNumber} parsed empty tokens for: $raw", tokens.isNotEmpty())
                val stripped = FuriganaParser.stripFurigana(raw)
                assertFalse("Ch ${ch.chapterNumber} stripped still has brackets: $stripped", stripped.contains("[") && stripped.contains("]"))
            }
        }
    }

    @Test
    fun chapterSearchAcrossAll50ChaptersWorks() {
        val chapters = ChapterRegistry.getAllBundledChapters()
        fun matches(ch: ChapterData, q: String): Boolean {
            val lower = q.lowercase()
            return ch.titleJp.lowercase().contains(lower) ||
                ch.titleMm.lowercase().contains(lower) ||
                ch.vocabulary.any { it.kanji.contains(q) || it.kana.contains(q) || it.meaningMm.contains(q) } ||
                ch.grammarPoints.any { FuriganaParser.stripFurigana(it.patternJp).contains(q) || it.titleMm.contains(q) }
        }

        assertTrue(chapters.filter { matches(it, "感謝") }.any { it.chapterNumber == 50 })
        assertTrue(chapters.filter { matches(it, "尊敬語") }.any { it.chapterNumber == 49 })
        assertTrue(chapters.filter { matches(it, "はじめまして") }.any { it.chapterNumber == 1 })
    }

    @Test
    fun patchApplyAndRollbackWorksAtomically() = runBlocking {
        val patchDao = FakeChapterPatchDao()
        val patchManager = PatchManager(patchDao)

        val originalCh1 = ChapterRegistry.getBundledChapter(1)!!
        val patchedCh1 = originalCh1.copy(
            version = "1.0.1",
            studyTipMm = "Patched Teacher Note v1.0.1"
        )
        val json = patchManager.encodeChapter(patchedCh1)
        val result = patchManager.validateAndApplyPatch(json)
        assertTrue(result is PatchApplyResult.Success)

        val stored = patchDao.getPatch(1)
        assertNotNull(stored)
        val decoded = patchManager.decodeChapterOrNull(stored!!.patchJson)
        assertEquals("1.0.1", decoded!!.version)
        assertEquals("Patched Teacher Note v1.0.1", decoded.studyTipMm)

        // Apply invalid patch should fail safely without altering valid state
        val badResult = patchManager.validateAndApplyPatch("{invalid json")
        assertTrue(badResult is PatchApplyResult.Failure)
        assertEquals("1.0.1", patchDao.getPatch(1)?.patchVersion)

        // Rollback restores cleanly
        val rolledBack = patchManager.rollbackChapter(1)
        assertTrue(rolledBack)
        assertEquals(null, patchDao.getPatch(1))
    }

    @Test
    fun errorReportCapturesVersionChapterScreenAndDevice() = runBlocking {
        val bugDao = FakeBugReportDao()
        val errorReportManager = ErrorReportManager(bugDao)
        errorReportManager.currentScreenName = "ChapterDetail"
        errorReportManager.currentChapterId = 44
        errorReportManager.currentDataVersion = "1.0.0"

        errorReportManager.logReport(
            title = "Typo check",
            details = "Testing bug report capture",
            chapterId = 44
        )
        val reports = bugDao.observeAllReports().first()
        assertEquals(1, reports.size)
        val formatted = errorReportManager.formatShareText(reports.first())
        assertTrue(formatted.contains("Chapter ID: 44"))
        assertTrue(formatted.contains("Screen: ChapterDetail"))
        assertTrue(formatted.contains("Data Version: 1.0.0"))
        assertTrue(formatted.contains("App Version:"))
    }

    @Test
    fun kanjiExtrasCoverAllThreeGroupTypesAndTips() {
        val types = KanjiExtrasRepository.kanjiGroups.map { it.category }.toSet()
        assertTrue(types.contains(KanjiGroupType.SIMILAR_CATEGORY))
        assertTrue(types.contains(KanjiGroupType.ANTONYM))
        assertTrue(types.contains(KanjiGroupType.LOOK_ALIKE))
        assertTrue(KanjiExtrasRepository.studyGuideTips.isNotEmpty())
    }

    @Test
    fun kanjiFlashcardsAndThemeModesAreComplete() {
        val cards = KanjiFlashcardsRepository.cards
        assertTrue("Expected at least 300 N5-N4 Kanji flashcards, got ${cards.size}", cards.size >= 300)
        assertEquals(cards.size, cards.map { it.id }.toSet().size)
        assertEquals(cards.size, cards.map { it.kanji }.toSet().size)
        assertTrue(cards.any { it.jlptLevel == JlptLevel.N5 })
        assertTrue(cards.any { it.jlptLevel == JlptLevel.N4 })
        cards.forEach { card ->
            assertTrue(card.kanji.isNotBlank())
            assertTrue(card.meaningMm.isNotBlank())
            assertTrue(card.compounds.size >= 2)
            assertTrue(card.antonyms.isNotEmpty())
            assertTrue(card.memoryTipMm.isNotBlank())
        }

        val modes = AppThemeMode.entries.toSet()
        assertTrue(modes.contains(AppThemeMode.LIGHT))
        assertTrue(modes.contains(AppThemeMode.DARK))
        assertTrue(modes.contains(AppThemeMode.SEPIA))
    }
}

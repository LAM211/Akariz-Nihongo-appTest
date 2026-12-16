package com.example.data

import com.example.data.curriculum.ChapterRegistry
import com.example.data.curriculum.ErrorReportManager
import com.example.data.curriculum.PatchApplyResult
import com.example.data.curriculum.PatchManager
import com.example.data.local.AppDatabase
import com.example.data.local.BookmarkEntity
import com.example.data.local.BugReportEntity
import com.example.data.local.ChapterPatchEntity
import com.example.data.local.ChapterProgressEntity
import com.example.model.ChapterData
import com.example.model.SearchHit
import com.example.util.FuriganaParser
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flowOf

class CurriculumRepository(
    private val db: AppDatabase,
    val patchManager: PatchManager,
    val errorReportManager: ErrorReportManager
) {
    private val progressDao = db.chapterProgressDao()
    private val bookmarkDao = db.bookmarkDao()
    private val patchDao = db.chapterPatchDao()
    private val bugReportDao = db.bugReportDao()

    val allProgressFlow: Flow<List<ChapterProgressEntity>> = progressDao.observeAllProgress()
    val allBookmarksFlow: Flow<List<BookmarkEntity>> = bookmarkDao.observeAllBookmarks()
    val allPatchesFlow: Flow<List<ChapterPatchEntity>> = patchDao.observeAllPatches()
    val allBugReportsFlow: Flow<List<BugReportEntity>> = bugReportDao.observeAllReports()

    fun observeAllChapters(): Flow<List<ChapterData>> {
        return combine(flowOf(Unit), allPatchesFlow) { _, patches ->
            val patchMap = patches.associateBy { it.chapterNumber }
            ChapterRegistry.getAllBundledChapters().map { bundled ->
                val patch = patchMap[bundled.chapterNumber]
                if (patch != null) {
                    patchManager.decodeChapterOrNull(patch.patchJson) ?: bundled
                } else {
                    bundled
                }
            }
        }
    }

    fun observeChapter(chapterNumber: Int): Flow<ChapterData?> {
        return combine(flowOf(chapterNumber), allPatchesFlow) { num, patches ->
            val bundled = ChapterRegistry.getBundledChapter(num) ?: return@combine null
            val patch = patches.firstOrNull { it.chapterNumber == num }
            if (patch != null) {
                patchManager.decodeChapterOrNull(patch.patchJson) ?: bundled
            } else {
                bundled
            }
        }
    }

    suspend fun toggleSectionCompletion(chapterNumber: Int, section: String) {
        val current = progressDao.getChapterProgressOnce(chapterNumber)
            ?: ChapterProgressEntity(chapterNumber = chapterNumber)
        val updated = when (section) {
            "VOCAB" -> current.copy(vocabDone = !current.vocabDone, updatedAt = System.currentTimeMillis())
            "GRAMMAR" -> current.copy(grammarDone = !current.grammarDone, updatedAt = System.currentTimeMillis())
            "PRACTICE" -> current.copy(practiceDone = !current.practiceDone, updatedAt = System.currentTimeMillis())
            "KAIWA" -> current.copy(conversationDone = !current.conversationDone, updatedAt = System.currentTimeMillis())
            else -> current
        }
        progressDao.upsertProgress(updated)
    }

    suspend fun markChapterComplete(chapterNumber: Int, completed: Boolean) {
        progressDao.upsertProgress(
            ChapterProgressEntity(
                chapterNumber = chapterNumber,
                vocabDone = completed,
                grammarDone = completed,
                practiceDone = completed,
                conversationDone = completed,
                updatedAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun toggleBookmark(
        id: String,
        itemType: String,
        chapterNumber: Int,
        titleJp: String,
        subText: String,
        meaningMm: String
    ) {
        if (bookmarkDao.exists(id)) {
            bookmarkDao.deleteBookmarkById(id)
        } else {
            bookmarkDao.insertBookmark(
                BookmarkEntity(
                    id = id,
                    itemType = itemType,
                    chapterNumber = chapterNumber,
                    titleJp = titleJp,
                    subText = subText,
                    meaningMm = meaningMm
                )
            )
        }
    }

    suspend fun removeBookmark(id: String) {
        bookmarkDao.deleteBookmarkById(id)
    }

    suspend fun applyPatchJson(rawJson: String): PatchApplyResult {
        return patchManager.validateAndApplyPatch(rawJson)
    }

    suspend fun rollbackPatch(chapterNumber: Int): Boolean {
        return patchManager.rollbackChapter(chapterNumber)
    }

    suspend fun submitBugReport(
        title: String,
        details: String,
        chapterId: Int? = null,
        screenName: String = errorReportManager.currentScreenName
    ) {
        errorReportManager.logReport(title, details, chapterId, screenName)
    }

    suspend fun deleteBugReport(id: Long) {
        bugReportDao.deleteReport(id)
    }

    fun searchOffline(chapters: List<ChapterData>, rawQuery: String): List<SearchHit> {
        val q = rawQuery.trim().lowercase()
        if (q.isEmpty()) return emptyList()

        val hits = mutableListOf<SearchHit>()
        val chapterNumberQuery = q.removePrefix("ch").removePrefix("chapter").removePrefix("lesson").trim().toIntOrNull()

        for (ch in chapters) {
            if (chapterNumberQuery == ch.chapterNumber ||
                ch.titleJp.lowercase().contains(q) ||
                ch.titleMm.lowercase().contains(q) ||
                ch.themeMm.lowercase().contains(q)
            ) {
                hits.add(
                    SearchHit(
                        id = "ch_${ch.chapterNumber}",
                        chapterNumber = ch.chapterNumber,
                        sectionType = "အခန်း ${ch.chapterNumber}",
                        primaryJp = ch.titleJp,
                        secondaryText = "${ch.book.titleJp} • ${ch.jlptLevel.label}",
                        meaningMm = ch.titleMm
                    )
                )
            }

            for (v in ch.vocabulary) {
                if (v.kanji.lowercase().contains(q) ||
                    v.kana.lowercase().contains(q) ||
                    v.meaningMm.lowercase().contains(q) ||
                    v.partOfSpeech.lowercase().contains(q)
                ) {
                    hits.add(
                        SearchHit(
                            id = "vocab_${ch.chapterNumber}_${v.id}",
                            chapterNumber = ch.chapterNumber,
                            sectionType = "ဝေါဟာရ",
                            primaryJp = if (v.kanji.isNotBlank()) "${v.kanji} (${v.kana})" else v.kana,
                            secondaryText = v.partOfSpeech,
                            meaningMm = v.meaningMm
                        )
                    )
                }
            }

            for (g in ch.grammarPoints) {
                val plainPattern = FuriganaParser.stripFurigana(g.patternJp)
                if (plainPattern.lowercase().contains(q) ||
                    g.titleMm.lowercase().contains(q) ||
                    g.explanationMm.lowercase().contains(q)
                ) {
                    hits.add(
                        SearchHit(
                            id = "gram_${ch.chapterNumber}_${g.id}",
                            chapterNumber = ch.chapterNumber,
                            sectionType = "သဒ္ဒါ",
                            primaryJp = plainPattern,
                            secondaryText = g.titleMm,
                            meaningMm = g.explanationMm.take(120)
                        )
                    )
                }
            }

            if (hits.size >= 80) break
        }
        return hits.take(80)
    }
}

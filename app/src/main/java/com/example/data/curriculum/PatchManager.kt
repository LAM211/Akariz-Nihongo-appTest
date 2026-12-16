package com.example.data.curriculum

import com.example.data.local.ChapterPatchDao
import com.example.model.ChapterData
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory

sealed class PatchApplyResult {
    data class Success(val chapterNumber: Int, val newVersion: String) : PatchApplyResult()
    data class Failure(val reasonMm: String) : PatchApplyResult()
}

class PatchManager(private val patchDao: ChapterPatchDao) {
    private val moshi: Moshi = Moshi.Builder()
        .addLast(KotlinJsonAdapterFactory())
        .build()

    private val chapterAdapter = moshi.adapter(ChapterData::class.java)

    fun decodeChapterOrNull(json: String): ChapterData? {
        return runCatching { chapterAdapter.fromJson(json) }.getOrNull()
    }

    fun encodeChapter(chapter: ChapterData): String {
        return chapterAdapter.toJson(chapter)
    }

    suspend fun validateAndApplyPatch(rawJson: String): PatchApplyResult {
        val parsed = runCatching { chapterAdapter.fromJson(rawJson) }.getOrElse { err ->
            return PatchApplyResult.Failure("JSON ဖွဲ့စည်းပုံ မှားယွင်းနေပါသည်: ${err.localizedMessage ?: "Invalid JSON"}")
        } ?: return PatchApplyResult.Failure("Patch JSON အချက်အလက် မပြည့်စုံပါ။")

        if (parsed.chapterNumber !in 1..50) {
            return PatchApplyResult.Failure("အခန်းနံပါတ် (${parsed.chapterNumber}) သည် ၁ မှ ၅၀ အတွင်း ဖြစ်ရပါမည်။")
        }
        if (parsed.titleJp.isBlank() || parsed.vocabulary.isEmpty() || parsed.grammarPoints.isEmpty()) {
            return PatchApplyResult.Failure("အခန်းခေါင်းစဉ်၊ ဝေါဟာရနှင့် သဒ္ဒါအချက်အလက်များ မဖြစ်မနေ ပါဝင်ရပါမည်။")
        }

        patchDao.applyAtomically(
            chapterNumber = parsed.chapterNumber,
            newVersion = parsed.version,
            newJson = rawJson
        )
        return PatchApplyResult.Success(parsed.chapterNumber, parsed.version)
    }

    suspend fun rollbackChapter(chapterNumber: Int): Boolean {
        return patchDao.rollbackAtomically(chapterNumber)
    }
}

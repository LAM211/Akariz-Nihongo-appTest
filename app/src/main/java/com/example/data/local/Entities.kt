package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "chapter_progress")
data class ChapterProgressEntity(
    @PrimaryKey val chapterNumber: Int,
    val vocabDone: Boolean = false,
    val grammarDone: Boolean = false,
    val practiceDone: Boolean = false,
    val conversationDone: Boolean = false,
    val updatedAt: Long = System.currentTimeMillis()
) {
    val completionFraction: Float
        get() {
            var count = 0
            if (vocabDone) count++
            if (grammarDone) count++
            if (practiceDone) count++
            if (conversationDone) count++
            return count / 4f
        }

    val isFullyCompleted: Boolean
        get() = vocabDone && grammarDone && practiceDone && conversationDone
}

@Entity(tableName = "bookmarks")
data class BookmarkEntity(
    @PrimaryKey val id: String,
    val itemType: String, // "CHAPTER", "VOCAB", "GRAMMAR", "SENTENCE"
    val chapterNumber: Int,
    val titleJp: String,
    val subText: String,
    val meaningMm: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "chapter_patches")
data class ChapterPatchEntity(
    @PrimaryKey val chapterNumber: Int,
    val patchVersion: String,
    val patchJson: String,
    val previousJson: String? = null,
    val previousVersion: String? = null,
    val appliedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "bug_reports")
data class BugReportEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val errorTitle: String,
    val errorDetails: String,
    val appVersion: String,
    val dataVersion: String,
    val chapterId: Int?,
    val screenName: String,
    val deviceInfo: String,
    val createdAt: Long = System.currentTimeMillis()
)

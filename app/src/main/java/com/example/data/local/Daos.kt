package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface ChapterProgressDao {
    @Query("SELECT * FROM chapter_progress ORDER BY chapterNumber ASC")
    fun observeAllProgress(): Flow<List<ChapterProgressEntity>>

    @Query("SELECT * FROM chapter_progress WHERE chapterNumber = :chapterNumber")
    fun observeChapterProgress(chapterNumber: Int): Flow<ChapterProgressEntity?>

    @Query("SELECT * FROM chapter_progress WHERE chapterNumber = :chapterNumber")
    suspend fun getChapterProgressOnce(chapterNumber: Int): ChapterProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertProgress(progress: ChapterProgressEntity)
}

@Dao
interface BookmarkDao {
    @Query("SELECT * FROM bookmarks ORDER BY createdAt DESC")
    fun observeAllBookmarks(): Flow<List<BookmarkEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBookmark(bookmark: BookmarkEntity)

    @Query("DELETE FROM bookmarks WHERE id = :id")
    suspend fun deleteBookmarkById(id: String)

    @Query("SELECT EXISTS(SELECT 1 FROM bookmarks WHERE id = :id)")
    suspend fun exists(id: String): Boolean
}

@Dao
interface ChapterPatchDao {
    @Query("SELECT * FROM chapter_patches ORDER BY chapterNumber ASC")
    fun observeAllPatches(): Flow<List<ChapterPatchEntity>>

    @Query("SELECT * FROM chapter_patches WHERE chapterNumber = :chapterNumber")
    suspend fun getPatch(chapterNumber: Int): ChapterPatchEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertPatch(patch: ChapterPatchEntity)

    @Query("DELETE FROM chapter_patches WHERE chapterNumber = :chapterNumber")
    suspend fun deletePatch(chapterNumber: Int)

    @Transaction
    suspend fun applyAtomically(
        chapterNumber: Int,
        newVersion: String,
        newJson: String
    ) {
        val current = getPatch(chapterNumber)
        upsertPatch(
            ChapterPatchEntity(
                chapterNumber = chapterNumber,
                patchVersion = newVersion,
                patchJson = newJson,
                previousJson = current?.patchJson,
                previousVersion = current?.patchVersion,
                appliedAt = System.currentTimeMillis()
            )
        )
    }

    @Transaction
    suspend fun rollbackAtomically(chapterNumber: Int): Boolean {
        val current = getPatch(chapterNumber) ?: return false
        val prevJson = current.previousJson
        val prevVer = current.previousVersion
        return if (prevJson != null && prevVer != null) {
            upsertPatch(
                ChapterPatchEntity(
                    chapterNumber = chapterNumber,
                    patchVersion = prevVer,
                    patchJson = prevJson,
                    previousJson = null,
                    previousVersion = null,
                    appliedAt = System.currentTimeMillis()
                )
            )
            true
        } else {
            deletePatch(chapterNumber)
            true
        }
    }
}

@Dao
interface BugReportDao {
    @Query("SELECT * FROM bug_reports ORDER BY createdAt DESC")
    fun observeAllReports(): Flow<List<BugReportEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReport(report: BugReportEntity): Long

    @Query("DELETE FROM bug_reports WHERE id = :id")
    suspend fun deleteReport(id: Long)

    @Query("DELETE FROM bug_reports")
    suspend fun clearAll()
}

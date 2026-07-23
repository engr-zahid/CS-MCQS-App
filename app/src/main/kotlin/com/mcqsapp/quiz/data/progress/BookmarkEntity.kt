package com.mcqsapp.quiz.data.progress

import androidx.room.Dao
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "bookmarks", primaryKeys = ["subjectSlug", "questionId"])
data class BookmarkEntity(
    val subjectSlug: String,
    val questionId: Int,
    val createdAtEpochMs: Long,
)

data class SubjectBookmarkCount(
    val subjectSlug: String,
    val count: Int,
)

@Dao
interface BookmarkDao {
    @Query("SELECT EXISTS(SELECT 1 FROM bookmarks WHERE subjectSlug = :slug AND questionId = :questionId)")
    fun observeIsBookmarked(slug: String, questionId: Int): Flow<Boolean>

    /** Drives the top-level bookmarks screen - one row per subject, no content database touched. */
    @Query("SELECT subjectSlug, COUNT(*) as count FROM bookmarks GROUP BY subjectSlug")
    fun observeCountsBySubject(): Flow<List<SubjectBookmarkCount>>

    @Query("SELECT * FROM bookmarks WHERE subjectSlug = :slug ORDER BY questionId")
    fun observeForSubject(slug: String): Flow<List<BookmarkEntity>>

    @Query("SELECT questionId FROM bookmarks WHERE subjectSlug = :slug")
    suspend fun getQuestionIdsForSubject(slug: String): List<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entity: BookmarkEntity)

    @Query("DELETE FROM bookmarks WHERE subjectSlug = :slug AND questionId = :questionId")
    suspend fun delete(slug: String, questionId: Int)
}

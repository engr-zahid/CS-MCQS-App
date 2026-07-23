package com.mcqsapp.quiz.data.progress

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [QuestionProgressEntity::class, UserStatsEntity::class, BookmarkEntity::class],
    version = 3,
    exportSchema = false,
)
abstract class ProgressDatabase : RoomDatabase() {
    abstract fun questionProgressDao(): QuestionProgressDao
    abstract fun userStatsDao(): UserStatsDao
    abstract fun bookmarkDao(): BookmarkDao

    companion object {
        @Volatile
        private var instance: ProgressDatabase? = null

        private val CREATE_BOOKMARKS_TABLE = "CREATE TABLE IF NOT EXISTS bookmarks (" +
            "subjectSlug TEXT NOT NULL, " +
            "questionId INTEGER NOT NULL, " +
            "createdAtEpochMs INTEGER NOT NULL, " +
            "PRIMARY KEY(subjectSlug, questionId))"

        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(CREATE_BOOKMARKS_TABLE)
            }
        }

        // Bumped past 2 because a couple of local branches used version 2 for unrelated,
        // mutually incompatible schemas. This one re-applies the bookmarks table (IF NOT
        // EXISTS, so it's a no-op if already present) so any of those installs settle
        // on the same shape without losing question_progress/user_stats data.
        private val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(CREATE_BOOKMARKS_TABLE)
            }
        }

        fun get(context: Context): ProgressDatabase =
            instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    ProgressDatabase::class.java,
                    "progress.db",
                )
                    .addMigrations(MIGRATION_1_2, MIGRATION_2_3)
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { instance = it }
            }
    }
}

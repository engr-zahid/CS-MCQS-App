package com.mcqsapp.quiz.data.progress

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [
        QuestionProgressEntity::class,
        UserStatsEntity::class,
        SubjectAggregateEntity::class,
        BookmarkEntity::class,
    ],
    version = 5,
    exportSchema = false,
)
abstract class ProgressDatabase : RoomDatabase() {
    abstract fun questionProgressDao(): QuestionProgressDao
    abstract fun userStatsDao(): UserStatsDao
    abstract fun subjectAggregateDao(): SubjectAggregateDao
    abstract fun bookmarkDao(): BookmarkDao

    companion object {
        @Volatile
        private var instance: ProgressDatabase? = null

        private const val CREATE_SUBJECT_AGGREGATES_TABLE = "CREATE TABLE IF NOT EXISTS subject_aggregates (" +
            "subjectSlug TEXT NOT NULL PRIMARY KEY, " +
            "totalTopics INTEGER NOT NULL, " +
            "completedTopics INTEGER NOT NULL, " +
            "topicWeightedFraction REAL NOT NULL, " +
            "lastTopicName TEXT, " +
            "lastTopicStartId INTEGER NOT NULL, " +
            "lastTopicEndId INTEGER NOT NULL, " +
            "updatedAtEpochMs INTEGER NOT NULL)"

        private const val CREATE_BOOKMARKS_TABLE = "CREATE TABLE IF NOT EXISTS bookmarks (" +
            "subjectSlug TEXT NOT NULL, " +
            "questionId INTEGER NOT NULL, " +
            "createdAtEpochMs INTEGER NOT NULL, " +
            "PRIMARY KEY(subjectSlug, questionId))"

        // Re-applies both new tables (IF NOT EXISTS, so no-ops where already present) at every
        // step. Two branches independently used version 2 (and 3) for unrelated schemas, so a
        // device could be sitting at any of those version numbers with only one of the two
        // tables - walking it through to version 4 guarantees both end up present either way.
        private fun createNewTables(db: SupportSQLiteDatabase) {
            db.execSQL(CREATE_SUBJECT_AGGREGATES_TABLE)
            db.execSQL(CREATE_BOOKMARKS_TABLE)
        }

        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) = createNewTables(db)
        }
        private val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) = createNewTables(db)
        }
        private val MIGRATION_3_4 = object : Migration(3, 4) {
            override fun migrate(db: SupportSQLiteDatabase) = createNewTables(db)
        }

        // Backs the Mistake Vault's "your answer" line.
        private val MIGRATION_4_5 = object : Migration(4, 5) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE question_progress ADD COLUMN lastWrongOptionIndex INTEGER")
            }
        }

        fun get(context: Context): ProgressDatabase =
            instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    ProgressDatabase::class.java,
                    "progress.db",
                )
                    .addMigrations(MIGRATION_1_2, MIGRATION_2_3, MIGRATION_3_4, MIGRATION_4_5)
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { instance = it }
            }
    }
}

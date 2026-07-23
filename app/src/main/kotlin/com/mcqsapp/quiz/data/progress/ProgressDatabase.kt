package com.mcqsapp.quiz.data.progress

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [QuestionProgressEntity::class, UserStatsEntity::class, SubjectAggregateEntity::class],
    version = 2,
    exportSchema = false,
)
abstract class ProgressDatabase : RoomDatabase() {
    abstract fun questionProgressDao(): QuestionProgressDao
    abstract fun userStatsDao(): UserStatsDao
    abstract fun subjectAggregateDao(): SubjectAggregateDao

    companion object {
        @Volatile
        private var instance: ProgressDatabase? = null

        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS subject_aggregates (" +
                        "subjectSlug TEXT NOT NULL PRIMARY KEY, " +
                        "totalTopics INTEGER NOT NULL, " +
                        "completedTopics INTEGER NOT NULL, " +
                        "topicWeightedFraction REAL NOT NULL, " +
                        "lastTopicName TEXT, " +
                        "lastTopicStartId INTEGER NOT NULL, " +
                        "lastTopicEndId INTEGER NOT NULL, " +
                        "updatedAtEpochMs INTEGER NOT NULL)",
                )
            }
        }

        fun get(context: Context): ProgressDatabase =
            instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    ProgressDatabase::class.java,
                    "progress.db",
                ).addMigrations(MIGRATION_1_2).build().also { instance = it }
            }
    }
}

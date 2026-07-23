package com.mcqsapp.quiz.data.progress

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [QuestionProgressEntity::class, UserStatsEntity::class],
    version = 1,
    exportSchema = false,
)
abstract class ProgressDatabase : RoomDatabase() {
    abstract fun questionProgressDao(): QuestionProgressDao
    abstract fun userStatsDao(): UserStatsDao

    companion object {
        @Volatile
        private var instance: ProgressDatabase? = null

        fun get(context: Context): ProgressDatabase =
            instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    ProgressDatabase::class.java,
                    "progress.db",
                ).build().also { instance = it }
            }
    }
}

package com.mcqsapp.quiz.data.content

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import java.io.File
import java.util.concurrent.ConcurrentHashMap

/**
 * The question banks ship as pre-built, read-only SQLite files under assets/databases/.
 * SQLite can't open a file straight out of the APK, so each subject's file is copied to
 * app-private storage once (on first use) and then opened read-only from there.
 */
object ContentDatabaseProvider {
    private val openDatabases = ConcurrentHashMap<String, SQLiteDatabase>()

    fun getDatabase(context: Context, slug: String): SQLiteDatabase {
        openDatabases[slug]?.let { if (it.isOpen) return it }

        synchronized(this) {
            openDatabases[slug]?.let { if (it.isOpen) return it }

            val destDir = File(context.filesDir, "content_db")
            if (!destDir.exists()) destDir.mkdirs()
            val destFile = File(destDir, "$slug.sqlite")

            if (!destFile.exists()) {
                val tmpFile = File(destDir, "$slug.sqlite.tmp")
                context.assets.open("databases/$slug.sqlite").use { input ->
                    tmpFile.outputStream().use { output -> input.copyTo(output) }
                }
                tmpFile.renameTo(destFile)
            }

            val db = SQLiteDatabase.openDatabase(
                destFile.absolutePath,
                null,
                SQLiteDatabase.OPEN_READONLY,
            )
            openDatabases[slug] = db
            return db
        }
    }
}

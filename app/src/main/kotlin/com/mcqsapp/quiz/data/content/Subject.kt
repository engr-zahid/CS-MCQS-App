package com.mcqsapp.quiz.data.content

import android.content.Context

data class Subject(
    val slug: String,
    val displayName: String,
    val emoji: String,
    val colorHex: String,
    val questionCount: Int,
)

object SubjectCatalog {
    @Volatile
    private var cached: List<Subject>? = null

    fun loadAll(context: Context): List<Subject> {
        cached?.let { return it }
        synchronized(this) {
            cached?.let { return it }
            val text = context.assets.open("subjects_manifest.txt").bufferedReader().use { it.readText() }
            // Manifest line order is curated basics -> advanced; preserve it as-is.
            val subjects = text.lineSequence()
                .filter { it.isNotBlank() }
                .map { line ->
                    val parts = line.split("|")
                    Subject(
                        slug = parts[0],
                        displayName = parts[1],
                        emoji = parts[2],
                        colorHex = parts[3],
                        questionCount = parts[4].toInt(),
                    )
                }
                .toList()
            cached = subjects
            return subjects
        }
    }
}

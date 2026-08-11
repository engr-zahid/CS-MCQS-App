package com.mcqsapp.quiz.ui.subjects

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.compositeOver
import com.mcqsapp.quiz.ui.theme.DuoNightBackground

data class SubjectPalette(val accent: Color, val tint: Color)

/** Explicit accent+tint for subjects with a designer-specified color; everything else
 *  derives its tint from the subject's existing [colorHex][com.mcqsapp.quiz.data.content.Subject.colorHex]. */
private val NAMED_PALETTE: Map<String, SubjectPalette> = mapOf(
    "computer_fundamentals" to SubjectPalette(Color(0xFF378ADD), Color(0xFF0C447C)),
    "ict" to SubjectPalette(Color(0xFF1D9E75), Color(0xFF04342C)),
    "it_knowledge" to SubjectPalette(Color(0xFFEF9F27), Color(0xFF412402)),
    "ms_office" to SubjectPalette(Color(0xFF7F77DD), Color(0xFF26215C)),
    "html" to SubjectPalette(Color(0xFFD85A30), Color(0xFF4A1B0C)),
    "cpp" to SubjectPalette(Color(0xFF7F77DD), Color(0xFF26215C)),
    "java" to SubjectPalette(Color(0xFFD85A30), Color(0xFF4A1B0C)),
)

fun subjectPalette(slug: String, fallbackColorHex: String): SubjectPalette {
    NAMED_PALETTE[slug]?.let { return it }
    val accent = runCatching { Color(android.graphics.Color.parseColor(fallbackColorHex)) }
        .getOrDefault(Color(0xFF378ADD))
    val tint = accent.copy(alpha = 0.28f).compositeOver(DuoNightBackground)
    return SubjectPalette(accent, tint)
}

/** Short 2-4 letter tag for a subject's icon tile, e.g. "Computer Networks" -> "CN". */
fun subjectCode(displayName: String): String {
    val words = displayName.split(Regex("[^A-Za-z]+")).filter { it.isNotEmpty() }
    return when {
        words.isEmpty() -> "?"
        words.size == 1 -> words[0].take(if (words[0].length <= 4) words[0].length else 3).uppercase()
        else -> words.take(3).joinToString("") { it.first().uppercase() }
    }
}

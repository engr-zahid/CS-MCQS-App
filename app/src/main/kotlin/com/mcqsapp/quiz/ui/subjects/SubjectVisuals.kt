package com.mcqsapp.quiz.ui.subjects

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountTree
import androidx.compose.material.icons.filled.Architecture
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Coffee
import androidx.compose.material.icons.filled.Computer
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.DeveloperBoard
import androidx.compose.material.icons.filled.Dns
import androidx.compose.material.icons.filled.Engineering
import androidx.compose.material.icons.filled.Functions
import androidx.compose.material.icons.filled.GppGood
import androidx.compose.material.icons.filled.Hub
import androidx.compose.material.icons.filled.Lan
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Sensors
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.graphics.vector.ImageVector
import com.mcqsapp.quiz.ui.theme.DuoNightBackground

data class SubjectPalette(val accent: Color, val tint: Color)

/** Explicit accent+tint for subjects with a designer-specified color; everything else
 *  derives its tint from the subject's existing [colorHex][com.mcqsapp.quiz.data.content.Subject.colorHex]. */
private val NAMED_PALETTE: Map<String, SubjectPalette> = mapOf(
    "computer_fundamentals" to SubjectPalette(Color(0xFF378ADD), Color(0xFF0C447C)),
    "computer_fundamentals_pak" to SubjectPalette(Color(0xFF1D9E75), Color(0xFF085041)),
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

fun subjectIcon(slug: String): ImageVector = when (slug) {
    "computer_fundamentals", "computer_fundamentals_pak" -> Icons.Filled.Computer
    "ict" -> Icons.Filled.Wifi
    "it_knowledge" -> Icons.Filled.Lightbulb
    "ms_office" -> Icons.Filled.Description
    "html" -> Icons.Filled.Code
    "cpp" -> Icons.Filled.Code
    "java" -> Icons.Filled.Coffee
    "oop" -> Icons.Filled.AccountTree
    "data_structures" -> Icons.Filled.Hub
    "dld" -> Icons.Filled.Memory
    "coa" -> Icons.Filled.DeveloperBoard
    "os" -> Icons.Filled.Dns
    "os_architecture" -> Icons.Filled.Architecture
    "dbms" -> Icons.Filled.Storage
    "microprocessors" -> Icons.Filled.Memory
    "embedded_systems" -> Icons.Filled.DeveloperBoard
    "networking" -> Icons.Filled.Lan
    "network_security" -> Icons.Filled.Security
    "cyber_security" -> Icons.Filled.GppGood
    "cloud_computing" -> Icons.Filled.Cloud
    "iot" -> Icons.Filled.Sensors
    "software_engineering" -> Icons.Filled.Engineering
    "toc" -> Icons.Filled.Functions
    "compiler_design" -> Icons.Filled.Build
    "ai" -> Icons.Filled.Psychology
    "cs_general" -> Icons.Filled.School
    else -> Icons.Filled.Computer
}

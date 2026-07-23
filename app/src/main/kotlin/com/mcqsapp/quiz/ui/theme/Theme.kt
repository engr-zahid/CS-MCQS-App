package com.mcqsapp.quiz.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp

private val LightColors = lightColorScheme(
    primary = DuoGreen,
    onPrimary = Color.White,
    secondary = DuoBlue,
    tertiary = DuoGold,
    error = DuoRed,
    background = DuoBackground,
    surface = DuoSurface,
    onBackground = DuoTextPrimary,
    onSurface = DuoTextPrimary,
    outline = DuoBorder,
)

private val DarkColors = darkColorScheme(
    primary = DuoGreen,
    secondary = DuoBlue,
    tertiary = DuoGold,
    error = DuoRed,
)

/**
 * Fixed dark "lesson" palette used by the quiz screen specifically, independent of the
 * device's system theme setting — matching Duolingo's own lesson screens, which always
 * render dark regardless of whether the rest of the app (or OS) is in light mode.
 */
val DuoNightColors = darkColorScheme(
    primary = DuoGreen,
    onPrimary = DuoNightButtonTextOnBright,
    secondary = DuoBlue,
    tertiary = DuoGold,
    error = DuoRed,
    background = DuoNightBackground,
    surface = DuoNightBackground,
    onBackground = DuoNightTextPrimary,
    onSurface = DuoNightTextPrimary,
    outline = DuoNightBorder,
    surfaceVariant = DuoNightDisabledFace,
    onSurfaceVariant = DuoNightTextFaded,
)

val AppTypography = Typography(
    headlineLarge = Typography().headlineLarge.copy(fontWeight = FontWeight.ExtraBold),
    headlineMedium = Typography().headlineMedium.copy(fontWeight = FontWeight.Bold),
    titleLarge = Typography().titleLarge.copy(fontWeight = FontWeight.Bold),
    titleMedium = Typography().titleMedium.copy(fontWeight = FontWeight.Bold),
    bodyLarge = Typography().bodyLarge.copy(fontSize = 17.sp, lineHeight = 24.sp),
    labelLarge = Typography().labelLarge.copy(fontWeight = FontWeight.Bold, textAlign = TextAlign.Center),
)

@Composable
fun MCQSAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColors else LightColors
    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        content = content,
    )
}

/** Always-dark lesson theme, regardless of system light/dark setting. */
@Composable
fun MCQSNightTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DuoNightColors,
        typography = AppTypography,
        content = content,
    )
}

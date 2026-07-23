package com.mcqsapp.quiz.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.unit.dp
import com.mcqsapp.quiz.ui.theme.DuoGreen
import com.mcqsapp.quiz.ui.theme.DuoGreenDark
import com.mcqsapp.quiz.ui.theme.DuoNightButtonTextOnBright

/** A chunky, layered "3D" button in the Duolingo style: a darker slab peeking out from behind the face. */
@Composable
fun DuoButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    containerColor: Color = DuoGreen,
    shadowColor: Color = DuoGreenDark,
    contentColor: Color = DuoNightButtonTextOnBright,
) {
    val disabledFace = MaterialTheme.colorScheme.surfaceVariant
    val faceColor = if (enabled) containerColor else disabledFace
    val underColor = if (enabled) shadowColor else disabledFace.compositeOver(Color.Black.copy(alpha = 0.08f))
    val textColor = if (enabled) contentColor else MaterialTheme.colorScheme.onSurfaceVariant

    Box(modifier = modifier.fillMaxWidth()) {
        Box(
            Modifier
                .fillMaxWidth()
                .height(52.dp)
                .offset(y = 5.dp)
                .background(underColor, RoundedCornerShape(16.dp)),
        )
        Surface(
            onClick = onClick,
            enabled = enabled,
            shape = RoundedCornerShape(16.dp),
            color = faceColor,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
        ) {
            Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = text,
                    style = MaterialTheme.typography.labelLarge,
                    color = textColor,
                )
            }
        }
    }
}

package com.mcqsapp.quiz.ui.topics

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mcqsapp.quiz.data.content.Topic
import com.mcqsapp.quiz.ui.theme.DuoBlue
import com.mcqsapp.quiz.ui.theme.DuoGold
import com.mcqsapp.quiz.ui.theme.DuoGreen
import com.mcqsapp.quiz.ui.theme.DuoGreenDark
import com.mcqsapp.quiz.ui.theme.MCQSNightTheme

private val ZIGZAG_OFFSETS = listOf(0, 64, 108, 64, 0, -64, -108, -64)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopicListScreen(
    viewModel: TopicListViewModel,
    onBack: () -> Unit,
    onTopicClick: (Topic) -> Unit,
) {
    val topics by viewModel.uiState.collectAsStateWithLifecycle()
    val tint = remember(viewModel.subjectColorHex) {
        runCatching { Color(android.graphics.Color.parseColor(viewModel.subjectColorHex)) }
            .getOrDefault(DuoBlue)
    }
    val currentIndex = remember(topics) { topics.indexOfFirst { it.masteredCount < it.topic.questionCount } }
    val totalMastered = remember(topics) { topics.sumOf { it.masteredCount } }
    val totalQuestions = remember(topics) { topics.sumOf { it.topic.questionCount } }

    MCQSNightTheme {
        Scaffold(
            containerColor = MaterialTheme.colorScheme.background,
            topBar = {
                Column(modifier = Modifier.statusBarsPadding().padding(top = 8.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 4.dp, vertical = 4.dp),
                    ) {
                        IconButton(onClick = onBack) {
                            Icon(
                                Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back",
                                tint = MaterialTheme.colorScheme.onBackground,
                            )
                        }
                        Text(
                            text = "${viewModel.subjectEmoji}  ${viewModel.subjectName}",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onBackground,
                        )
                    }
                    if (totalQuestions > 0) {
                        SubjectStatsCard(mastered = totalMastered, total = totalQuestions, tint = tint)
                    }
                }
            },
        ) { padding ->
            LazyColumn(
                contentPadding = PaddingValues(vertical = 28.dp, horizontal = 16.dp),
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize(),
            ) {
                itemsIndexed(topics, key = { _, state -> state.topic.name + state.topic.startId }) { index, state ->
                    if (index > 0) {
                        PathConnector(
                            fromX = ZIGZAG_OFFSETS[(index - 1) % ZIGZAG_OFFSETS.size].dp,
                            toX = ZIGZAG_OFFSETS[index % ZIGZAG_OFFSETS.size].dp,
                            lit = state.masteredCount > 0 || index <= currentIndex,
                        )
                    }
                    TopicNode(
                        state = state,
                        offsetX = ZIGZAG_OFFSETS[index % ZIGZAG_OFFSETS.size].dp,
                        isCurrent = index == currentIndex,
                        tint = tint,
                        onClick = { onTopicClick(state.topic) },
                    )
                }
            }
        }
    }
}

@Composable
private fun SubjectStatsCard(mastered: Int, total: Int, tint: Color) {
    val progress = if (total > 0) mastered / total.toFloat() else 0f
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = tint.copy(alpha = 0.16f),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 6.dp),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(
                    text = "Your progress",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text(
                    text = "${(progress * 100).toInt()}%",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.ExtraBold,
                    color = tint,
                )
            }
            Spacer(Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = { progress },
                color = tint,
                trackColor = MaterialTheme.colorScheme.outline,
                strokeCap = androidx.compose.ui.graphics.StrokeCap.Round,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(12.dp),
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = "$mastered of $total mastered",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun PathConnector(fromX: Dp, toX: Dp, lit: Boolean) {
    val midX = (fromX + toX) / 2
    val dotColor = if (lit) DuoGreen else MaterialTheme.colorScheme.outline
    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier.offset(x = midX),
        ) {
            repeat(3) {
                Box(
                    modifier = Modifier
                        .size(6.dp)
                        .background(dotColor.copy(alpha = 0.6f), CircleShape),
                )
            }
        }
    }
}

@Composable
private fun TopicNode(state: TopicUiState, offsetX: Dp, isCurrent: Boolean, tint: Color, onClick: () -> Unit) {
    val isComplete = state.topic.questionCount > 0 && state.masteredCount == state.topic.questionCount
    val isStarted = state.masteredCount > 0
    val progress = if (state.topic.questionCount > 0) state.masteredCount / state.topic.questionCount.toFloat() else 0f

    val (faceColor, shadowColor, icon) = when {
        isComplete -> Triple(DuoGold, DuoGold.copy(alpha = 0.6f).compositeOver(Color.Black), Icons.Filled.Star)
        isStarted -> Triple(tint, tint.copy(alpha = 0.6f).compositeOver(Color.Black), Icons.Filled.PlayArrow)
        isCurrent -> Triple(DuoGreen, DuoGreenDark, Icons.Filled.PlayArrow)
        else -> Triple(MaterialTheme.colorScheme.surfaceVariant, MaterialTheme.colorScheme.surfaceVariant, Icons.Filled.PlayArrow)
    }

    val nodeSize = if (isCurrent) 76.dp else 64.dp
    val ringSize = nodeSize + 12.dp

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        contentAlignment = Alignment.Center,
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            if (isCurrent) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = DuoGreen,
                    modifier = Modifier
                        .offset(x = offsetX)
                        .padding(bottom = 6.dp),
                ) {
                    Text(
                        text = "START",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.Black,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 5.dp),
                    )
                }
            }

            Box(
                modifier = Modifier
                    .offset(x = offsetX)
                    .size(ringSize),
                contentAlignment = Alignment.Center,
            ) {
                if (isCurrent) {
                    PulsingHalo(size = ringSize + 14.dp)
                }
                if (isStarted && !isComplete) {
                    CircularProgressIndicator(
                        progress = { progress },
                        modifier = Modifier.fillMaxSize(),
                        strokeWidth = 4.dp,
                        color = tint,
                        trackColor = MaterialTheme.colorScheme.outline,
                    )
                }
                // 3D shadow slab peeking out below the face, like the CTA buttons.
                Box(
                    modifier = Modifier
                        .size(nodeSize)
                        .offset(y = 5.dp)
                        .background(shadowColor, CircleShape),
                )
                Surface(
                    onClick = onClick,
                    shape = CircleShape,
                    color = faceColor,
                    modifier = Modifier.size(nodeSize),
                ) {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                        Icon(
                            icon,
                            contentDescription = null,
                            tint = if (faceColor == MaterialTheme.colorScheme.surfaceVariant) {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            } else {
                                Color.Black
                            },
                            modifier = Modifier.size(if (isCurrent) 32.dp else 26.dp),
                        )
                    }
                }
            }

            Text(
                text = state.topic.name,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = if (isCurrent) FontWeight.ExtraBold else FontWeight.Medium,
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.Center,
                maxLines = 2,
                modifier = Modifier
                    .offset(x = offsetX)
                    .padding(top = 6.dp)
                    .width(120.dp),
            )
            Text(
                text = "${state.masteredCount}/${state.topic.questionCount}",
                style = MaterialTheme.typography.labelSmall,
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.offset(x = offsetX),
            )
        }
    }
}

/** The animated alpha is read only inside the draw lambda, so the pulse just redraws -
 *  it never recomposes or relayouts the node. Composed solely for the current topic. */
@Composable
private fun PulsingHalo(size: Dp) {
    val pulse by rememberInfiniteTransition(label = "pulse").animateFloat(
        initialValue = 0.35f,
        targetValue = 0.75f,
        animationSpec = infiniteRepeatable(tween(900, easing = LinearEasing), RepeatMode.Reverse),
        label = "pulseAlpha",
    )
    Box(
        modifier = Modifier
            .size(size)
            .drawBehind { drawCircle(DuoGreen.copy(alpha = pulse * 0.25f)) },
    )
}

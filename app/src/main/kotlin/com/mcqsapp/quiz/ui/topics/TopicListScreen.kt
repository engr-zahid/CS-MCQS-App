package com.mcqsapp.quiz.ui.topics

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mcqsapp.quiz.data.content.Topic
import com.mcqsapp.quiz.ui.theme.DuoBlue
import com.mcqsapp.quiz.ui.theme.DuoGold
import com.mcqsapp.quiz.ui.theme.DuoGreen
import com.mcqsapp.quiz.ui.theme.MCQSNightTheme

private enum class TopicStatus { DONE, NEXT, OPEN, LOCKED }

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
    val completedCount = remember(topics) { topics.count { it.topic.questionCount > 0 && it.masteredCount >= it.topic.questionCount } }

    MCQSNightTheme {
        Scaffold(
            containerColor = MaterialTheme.colorScheme.background,
            topBar = {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(horizontal = 4.dp, vertical = 4.dp),
                ) {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = MaterialTheme.colorScheme.onBackground,
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = viewModel.subjectName.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Text(
                            text = "Topics",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground,
                        )
                    }
                    Surface(shape = RoundedCornerShape(10.dp), color = tint.copy(alpha = 0.16f)) {
                        Text(
                            text = "$completedCount/${topics.size}",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.ExtraBold,
                            color = tint,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        )
                    }
                    Spacer(Modifier.width(4.dp))
                }
            },
        ) { padding ->
            LazyColumn(
                contentPadding = PaddingValues(vertical = 20.dp, horizontal = 20.dp),
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize(),
            ) {
                itemsIndexed(topics, key = { _, state -> state.topic.name + state.topic.startId }) { index, state ->
                    if (index > 0) {
                        PathConnector()
                    }
                    val status = topicStatus(state, index, currentIndex)
                    TopicPathRow(
                        state = state,
                        status = status,
                        index = index,
                        alignStart = index % 2 == 0,
                        tint = tint,
                        onClick = { onTopicClick(state.topic) },
                    )
                }
            }
        }
    }
}

private fun topicStatus(state: TopicUiState, index: Int, currentIndex: Int): TopicStatus = when {
    state.topic.questionCount > 0 && state.masteredCount >= state.topic.questionCount -> TopicStatus.DONE
    index == currentIndex -> TopicStatus.NEXT
    state.masteredCount > 0 -> TopicStatus.OPEN
    else -> TopicStatus.LOCKED
}

@Composable
private fun PathConnector() {
    Box(modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp), contentAlignment = Alignment.Center) {
        Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
            repeat(3) {
                Box(modifier = Modifier.size(4.dp).background(MaterialTheme.colorScheme.outline.copy(alpha = 0.5f), CircleShape))
            }
        }
    }
}

@Composable
private fun TopicPathRow(
    state: TopicUiState,
    status: TopicStatus,
    index: Int,
    alignStart: Boolean,
    tint: Color,
    onClick: () -> Unit,
) {
    Row(
        horizontalArrangement = if (alignStart) Arrangement.Start else Arrangement.End,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
    ) {
        if (alignStart) {
            TopicCircle(status = status, index = index, tint = tint, onClick = onClick)
            Spacer(Modifier.width(14.dp))
            TopicTextBlock(state = state, status = status, textAlign = TextAlign.Start)
        } else {
            TopicTextBlock(state = state, status = status, textAlign = TextAlign.End)
            Spacer(Modifier.width(14.dp))
            TopicCircle(status = status, index = index, tint = tint, onClick = onClick)
        }
    }
}

@Composable
private fun TopicCircle(status: TopicStatus, index: Int, tint: Color, onClick: () -> Unit) {
    val faceColor = when (status) {
        TopicStatus.DONE -> DuoGreen
        TopicStatus.NEXT -> tint
        TopicStatus.OPEN -> DuoGold
        TopicStatus.LOCKED -> MaterialTheme.colorScheme.surfaceVariant
    }
    val onFaceColor = if (status == TopicStatus.LOCKED) {
        MaterialTheme.colorScheme.onSurfaceVariant
    } else {
        Color.Black
    }
    // LOCKED intentionally has no caption - the dash glyph alone is enough, no "locked" wording.
    val tagText = when (status) {
        TopicStatus.DONE -> "DONE"
        TopicStatus.NEXT -> "NEXT"
        TopicStatus.OPEN -> "OPEN"
        TopicStatus.LOCKED -> null
    }

    Surface(
        onClick = onClick,
        shape = CircleShape,
        color = faceColor,
        modifier = Modifier.size(72.dp),
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxSize(),
        ) {
            when (status) {
                TopicStatus.DONE -> Icon(Icons.Filled.Check, contentDescription = null, tint = onFaceColor, modifier = Modifier.size(24.dp))
                TopicStatus.LOCKED -> Icon(Icons.Filled.Remove, contentDescription = null, tint = onFaceColor, modifier = Modifier.size(20.dp))
                else -> Text(
                    text = "${index + 1}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color = onFaceColor,
                )
            }
            if (tagText != null) {
                Text(
                    text = tagText,
                    fontSize = 8.sp,
                    fontWeight = FontWeight.Bold,
                    color = onFaceColor.copy(alpha = 0.75f),
                    modifier = Modifier.padding(top = 1.dp),
                )
            }
        }
    }
}

@Composable
private fun TopicTextBlock(state: TopicUiState, status: TopicStatus, textAlign: TextAlign) {
    val titleColor = if (status == TopicStatus.LOCKED) {
        MaterialTheme.colorScheme.onSurfaceVariant
    } else {
        MaterialTheme.colorScheme.onBackground
    }
    val metaText = when (status) {
        TopicStatus.DONE -> "${state.topic.questionCount} questions · mastered"
        TopicStatus.NEXT -> if (state.masteredCount > 0) {
            "${state.topic.questionCount} questions · in progress"
        } else {
            "${state.topic.questionCount} questions · not started"
        }
        TopicStatus.OPEN -> {
            val pct = if (state.topic.questionCount > 0) state.masteredCount * 100 / state.topic.questionCount else 0
            "${state.topic.questionCount} questions · $pct%"
        }
        TopicStatus.LOCKED -> "${state.topic.questionCount} questions · not started"
    }

    Column(modifier = Modifier.width(190.dp)) {
        Text(
            text = state.topic.name,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = if (status == TopicStatus.NEXT) FontWeight.ExtraBold else FontWeight.Bold,
            color = titleColor,
            textAlign = textAlign,
            maxLines = 2,
            modifier = Modifier.fillMaxWidth(),
        )
        Text(
            text = metaText,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = textAlign,
            modifier = Modifier.fillMaxWidth().padding(top = 2.dp),
        )
    }
}

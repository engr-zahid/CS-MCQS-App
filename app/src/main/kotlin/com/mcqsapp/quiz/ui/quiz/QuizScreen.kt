package com.mcqsapp.quiz.ui.quiz

import android.content.Intent
import android.widget.Toast
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mcqsapp.quiz.data.content.Question as ContentQuestion
import com.mcqsapp.quiz.data.progress.ProgressRepository
import com.mcqsapp.quiz.ui.components.DuoButton
import com.mcqsapp.quiz.ui.theme.DuoGold
import com.mcqsapp.quiz.ui.theme.DuoGreen
import com.mcqsapp.quiz.ui.theme.MCQSNightTheme

@Composable
fun QuizScreen(
    viewModel: QuizViewModel,
    subjectName: String,
    onClose: () -> Unit,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val isBookmarked by viewModel.isBookmarked.collectAsStateWithLifecycle()

    MCQSNightTheme {
        Surface(color = MaterialTheme.colorScheme.background, modifier = Modifier.fillMaxSize()) {
            when (val s = state) {
                is QuizScreenState.Loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Loading…")
                }
                is QuizScreenState.Question -> QuestionContent(
                    state = s,
                    subjectName = subjectName,
                    isBookmarked = isBookmarked,
                    onClose = onClose,
                    onSelect = viewModel::selectOption,
                    onCheck = viewModel::onCheck,
                    onContinue = viewModel::onContinue,
                    onToggleBookmark = viewModel::toggleBookmark,
                )
                is QuizScreenState.Complete -> SubjectCompleteContent(
                    state = s,
                    subjectName = subjectName,
                    onPracticeAgain = viewModel::resetProgress,
                    onDone = onClose,
                )
            }
        }
    }
}

private fun formatQuestion(question: ContentQuestion, subjectName: String, includeFooter: Boolean): String {
    val labels = listOf("A", "B", "C", "D")
    val optionLines = question.options.mapIndexed { index, option -> "${labels[index]}) $option" }
    val correctLabel = labels.getOrNull(question.correctIndex)
    val lines = buildList {
        add("${subjectName}: ${question.text}")
        addAll(optionLines)
        if (correctLabel != null) add("Correct answer: $correctLabel) ${question.options[question.correctIndex]}")
        if (includeFooter) {
            add("")
            add("Shared from the Computer Science MCQS app")
        }
    }
    return lines.joinToString("\n")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun QuestionContent(
    state: QuizScreenState.Question,
    subjectName: String,
    isBookmarked: Boolean,
    onClose: () -> Unit,
    onSelect: (Int) -> Unit,
    onCheck: () -> Unit,
    onContinue: () -> Unit,
    onToggleBookmark: () -> Unit,
) {
    val context = LocalContext.current
    val clipboardManager = LocalClipboardManager.current

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            Column(modifier = Modifier.statusBarsPadding().padding(top = 8.dp)) {
                AnimatedVisibility(visible = state.combo >= 2) {
                    Text(
                        text = "COMBO x${state.combo}",
                        style = MaterialTheme.typography.labelLarge,
                        color = DuoGreen,
                        fontWeight = FontWeight.ExtraBold,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 4.dp),
                    )
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 4.dp),
                ) {
                    IconButton(onClick = onClose) {
                        Icon(Icons.Filled.Close, contentDescription = "Close", tint = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    LinearProgressIndicator(
                        progress = { state.masteredCount / state.totalCount.toFloat() },
                        color = DuoGreen,
                        trackColor = MaterialTheme.colorScheme.outline,
                        strokeCap = androidx.compose.ui.graphics.StrokeCap.Round,
                        modifier = Modifier
                            .weight(1f)
                            .height(14.dp)
                            .padding(horizontal = 8.dp),
                    )
                    SessionXpPill(xp = state.sessionCorrect * ProgressRepository.XP_PER_CORRECT)
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth().padding(start = 16.dp, end = 4.dp),
                ) {
                    Text(
                        text = "Question ${state.questionNumber} of ${state.totalCount}",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.weight(1f),
                    )
                    RecentOutcomesRow(state.recentOutcomes, modifier = Modifier.padding(end = 8.dp))
                    IconButton(onClick = onToggleBookmark) {
                        Icon(
                            imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                            contentDescription = if (isBookmarked) "Remove bookmark" else "Bookmark this question",
                            tint = if (isBookmarked) DuoGold else MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    IconButton(onClick = {
                        val shareIntent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_TEXT, formatQuestion(state.question, subjectName, includeFooter = true))
                        }
                        context.startActivity(Intent.createChooser(shareIntent, "Share question via"))
                    }) {
                        Icon(
                            Icons.Filled.Share,
                            contentDescription = "Share this question",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    IconButton(onClick = {
                        clipboardManager.setText(AnnotatedString(formatQuestion(state.question, subjectName, includeFooter = false)))
                        Toast.makeText(context, "Question copied to clipboard", Toast.LENGTH_SHORT).show()
                    }) {
                        Icon(
                            Icons.Filled.ContentCopy,
                            contentDescription = "Copy this question",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        },
        bottomBar = {
            BottomFeedbackBar(state = state, onCheck = onCheck, onContinue = onContinue)
        },
    ) { padding ->
        AnimatedContent(targetState = state.question.id, label = "question") {
            Column(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp),
            ) {
                if (state.wasWrongBefore) {
                    WrongBeforeBadge()
                    Spacer(Modifier.height(10.dp))
                }
                Text(
                    text = state.question.text,
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                Spacer(Modifier.height(28.dp))
                state.question.options.forEachIndexed { index, option ->
                    OptionRow(
                        text = option,
                        state = optionVisualState(state, index),
                        onClick = { onSelect(index) },
                    )
                    Spacer(Modifier.height(12.dp))
                }
            }
        }
    }
}

@Composable
private fun WrongBeforeBadge() {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = DuoGold.copy(alpha = 0.16f),
        border = BorderStroke(1.dp, DuoGold.copy(alpha = 0.4f)),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
        ) {
            Icon(Icons.Filled.History, contentDescription = null, tint = DuoGold, modifier = Modifier.height(18.dp))
            Text(
                text = " You got this wrong before",
                style = MaterialTheme.typography.labelLarge,
                color = DuoGold,
            )
        }
    }
}

@Composable
private fun SessionXpPill(xp: Int) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = DuoGold.copy(alpha = 0.16f),
        border = BorderStroke(1.dp, DuoGold.copy(alpha = 0.4f)),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
        ) {
            Icon(Icons.Filled.Star, contentDescription = null, tint = DuoGold, modifier = Modifier.height(18.dp))
            Text(
                text = " $xp",
                style = MaterialTheme.typography.titleMedium,
                color = DuoGold,
            )
        }
    }
}

@Composable
private fun RecentOutcomesRow(outcomes: List<Boolean>, modifier: Modifier = Modifier) {
    if (outcomes.isEmpty()) return
    val emptyDotColor = MaterialTheme.colorScheme.outline
    Row(horizontalArrangement = Arrangement.spacedBy(4.dp), modifier = modifier) {
        outcomes.forEach { correct ->
            Box(
                modifier = Modifier
                    .size(7.dp)
                    .background(if (correct) DuoGreen else MaterialTheme.colorScheme.error, CircleShape),
            )
        }
        repeat((6 - outcomes.size).coerceAtLeast(0)) {
            Box(modifier = Modifier.size(7.dp).background(emptyDotColor.copy(alpha = 0.3f), CircleShape))
        }
    }
}

private enum class OptionVisual { NEUTRAL, SELECTED_UNREVEALED, CORRECT, WRONG, DIMMED }

private fun optionVisualState(state: QuizScreenState.Question, index: Int): OptionVisual = when {
    !state.isRevealed && state.selectedIndex == index -> OptionVisual.SELECTED_UNREVEALED
    !state.isRevealed -> OptionVisual.NEUTRAL
    index == state.question.correctIndex -> OptionVisual.CORRECT
    index == state.selectedIndex -> OptionVisual.WRONG
    else -> OptionVisual.DIMMED
}

@Composable
private fun OptionRow(text: String, state: OptionVisual, onClick: () -> Unit) {
    val neutralText = MaterialTheme.colorScheme.onSurface
    val outline = MaterialTheme.colorScheme.outline
    val background = MaterialTheme.colorScheme.background
    val blue = MaterialTheme.colorScheme.secondary
    val green = DuoGreen
    val red = MaterialTheme.colorScheme.error

    val accentColor = when (state) {
        OptionVisual.NEUTRAL -> null
        OptionVisual.SELECTED_UNREVEALED -> blue
        OptionVisual.CORRECT -> green
        OptionVisual.WRONG -> red
        OptionVisual.DIMMED -> null
    }
    val borderColor = accentColor ?: outline
    val textColor = when (state) {
        OptionVisual.DIMMED -> MaterialTheme.colorScheme.onSurfaceVariant
        else -> accentColor ?: neutralText
    }
    val enabled = state == OptionVisual.NEUTRAL || state == OptionVisual.SELECTED_UNREVEALED

    Surface(
        shape = RoundedCornerShape(18.dp),
        color = background,
        contentColor = textColor,
        border = BorderStroke(2.dp, borderColor),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(enabled = enabled, onClick = onClick),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 18.dp, vertical = 16.dp),
        ) {
            Text(text = text, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
            if (state == OptionVisual.CORRECT) {
                Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = green)
            } else if (state == OptionVisual.WRONG) {
                Icon(Icons.Filled.Cancel, contentDescription = null, tint = red)
            }
        }
    }
}

@Composable
private fun BottomFeedbackBar(
    state: QuizScreenState.Question,
    onCheck: () -> Unit,
    onContinue: () -> Unit,
) {
    val isCorrect = state.selectedIndex == state.question.correctIndex

    Column(modifier = Modifier.navigationBarsPadding()) {
        if (state.isRevealed) {
            val accentColor = if (isCorrect) DuoGreen else MaterialTheme.colorScheme.error
            Column(modifier = Modifier.fillMaxWidth().background(accentColor.copy(alpha = 0.14f))) {
                // Capped + scrollable so a long explanation can never push the CONTINUE
                // button off-screen and out of reach.
                Column(
                    modifier = Modifier
                        .heightIn(max = 260.dp)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 16.dp),
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = if (isCorrect) Icons.Filled.CheckCircle else Icons.Filled.Cancel,
                            contentDescription = null,
                            tint = accentColor,
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = if (isCorrect) "Amazing!" else "Not quite — you'll see this one again",
                            style = MaterialTheme.typography.titleLarge,
                            color = accentColor,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                    if (state.question.explanation.isNotBlank()) {
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = state.question.explanation,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
                Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
                    DuoButton(text = "CONTINUE", onClick = onContinue)
                }
            }
        } else {
            Column(modifier = Modifier.padding(16.dp)) {
                DuoButton(
                    text = "CHECK",
                    onClick = onCheck,
                    enabled = state.selectedIndex != null,
                )
            }
        }
    }
}

@Composable
private fun SubjectCompleteContent(
    state: QuizScreenState.Complete,
    subjectName: String,
    onPracticeAgain: () -> Unit,
    onDone: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Text(text = "🏆", fontSize = 72.sp)
        Spacer(Modifier.height(16.dp))
        Text(
            text = "All mastered!",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.onBackground,
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = "You've correctly answered all ${state.totalCount} questions in $subjectName.",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        if (state.sessionAttempts > 0) {
            Spacer(Modifier.height(8.dp))
            Text(
                text = "This session: ${state.sessionCorrect}/${state.sessionAttempts} correct",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Spacer(Modifier.height(40.dp))
        DuoButton(text = "PRACTICE AGAIN", onClick = onPracticeAgain)
        Spacer(Modifier.height(12.dp))
        DuoButton(
            text = "BACK TO SUBJECTS",
            onClick = onDone,
            containerColor = MaterialTheme.colorScheme.secondary,
            shadowColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.7f),
        )
    }
}

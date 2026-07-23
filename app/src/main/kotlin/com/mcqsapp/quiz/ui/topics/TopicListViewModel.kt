package com.mcqsapp.quiz.ui.topics

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mcqsapp.quiz.data.content.QuestionRepository
import com.mcqsapp.quiz.data.content.Topic
import com.mcqsapp.quiz.data.progress.ProgressRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class TopicUiState(val topic: Topic, val masteredCount: Int)

class TopicListViewModel(
    context: Context,
    val subjectSlug: String,
    val subjectName: String,
    val subjectEmoji: String,
    val subjectColorHex: String,
    private val questionRepository: QuestionRepository,
    progressRepository: ProgressRepository,
) : ViewModel() {

    private val topics = MutableStateFlow<List<Topic>>(emptyList())

    val uiState: StateFlow<List<TopicUiState>> = combine(
        topics,
        progressRepository.observeSubjectProgress(subjectSlug),
    ) { topicList, progress ->
        val masteredIds = progress.filter { it.isMastered }.map { it.questionId }.toSet()
        topicList.map { topic ->
            TopicUiState(topic, masteredIds.count { it in topic.startId..topic.endId })
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    init {
        viewModelScope.launch {
            topics.value = questionRepository.getTopics(subjectSlug)
        }
    }
}

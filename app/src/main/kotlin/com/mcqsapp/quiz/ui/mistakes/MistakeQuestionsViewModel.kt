package com.mcqsapp.quiz.ui.mistakes

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mcqsapp.quiz.data.content.Question
import com.mcqsapp.quiz.data.content.QuestionRepository
import com.mcqsapp.quiz.data.content.Subject
import com.mcqsapp.quiz.data.content.SubjectCatalog
import com.mcqsapp.quiz.data.progress.ProgressRepository
import com.mcqsapp.quiz.data.progress.QuestionProgressEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.withContext

/** One unmastered, previously-wrong question, with the option you last picked (if recorded) and its topic, if any. */
data class MistakeItem(
    val question: Question,
    val yourAnswerIndex: Int?,
    val topicName: String?,
)

/** Second level of the Mistake Vault: every currently-unmastered, previously-wrong question in one subject. */
class MistakeQuestionsViewModel(
    context: Context,
    private val slug: String,
    private val questionRepository: QuestionRepository,
    private val progressRepository: ProgressRepository,
) : ViewModel() {
    val subject: Subject = SubjectCatalog.loadAll(context).first { it.slug == slug }

    val items: StateFlow<List<MistakeItem>> = progressRepository.observeWrongForSubject(slug)
        .map { rows -> buildItems(rows) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    private suspend fun buildItems(rows: List<QuestionProgressEntity>): List<MistakeItem> =
        withContext(Dispatchers.IO) {
            if (rows.isEmpty()) return@withContext emptyList()
            val questionById = questionRepository.getQuestionsByIds(slug, rows.map { it.questionId }).associateBy { it.id }
            val topics = if (questionRepository.hasTopics(slug)) questionRepository.getTopics(slug) else emptyList()
            rows.mapNotNull { row ->
                val question = questionById[row.questionId] ?: return@mapNotNull null
                val topicName = topics.find { row.questionId in it.startId..it.endId }?.name
                MistakeItem(question, row.lastWrongOptionIndex, topicName)
            }.sortedBy { it.question.id }
        }
}

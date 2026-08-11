package com.mcqsapp.quiz.ui.quiz

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mcqsapp.quiz.data.content.Question as ContentQuestion
import com.mcqsapp.quiz.data.content.QuestionRepository
import com.mcqsapp.quiz.data.progress.AggregateRepository
import com.mcqsapp.quiz.data.progress.ProgressRepository
import com.mcqsapp.quiz.sound.SoundPlayer
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface QuizScreenState {
    data object Loading : QuizScreenState
    data class Question(
        val question: ContentQuestion,
        val questionNumber: Int,
        val masteredCount: Int,
        val totalCount: Int,
        val sessionCorrect: Int,
        val sessionAttempts: Int,
        val combo: Int,
        val wasWrongBefore: Boolean,
        val selectedIndex: Int?,
        val isRevealed: Boolean,
        /** Correct/wrong outcome of up to the last few submitted answers this session, oldest first. */
        val recentOutcomes: List<Boolean>,
    ) : QuizScreenState
    data class Complete(
        val masteredCount: Int,
        val totalCount: Int,
        val sessionCorrect: Int,
        val sessionAttempts: Int,
    ) : QuizScreenState
}

/** An id-inclusive [startId, endId] range scoping the session to one topic; null means the whole subject. */
data class TopicScope(val startId: Int, val endId: Int)

/**
 * Continuous, open-ended practice session over a subject's question bank (or, when [scope]
 * is set, just the questions belonging to one topic within it). Questions are presented in
 * id order. There's no fixed lesson size or lock: every not-yet-mastered question stays in
 * the queue; a correct answer retires a question for good, a wrong one is spaced a few
 * questions further down the queue so it resurfaces shortly after - not immediately, not at
 * a random far-off point - which is closer to how spaced recall is meant to work.
 */
class QuizViewModel(
    private val slug: String,
    private val scope: TopicScope?,
    /** When true, the session is restricted to this subject/scope's bookmarked questions only. */
    private val bookmarkedOnly: Boolean = false,
    /** When true, the session is restricted to this subject's currently-unmastered, previously-wrong questions (the Mistake Vault's "Retry"). */
    private val wrongOnly: Boolean = false,
    private val questionRepository: QuestionRepository,
    private val progressRepository: ProgressRepository,
    private val aggregateRepository: AggregateRepository,
    private val soundPlayer: SoundPlayer,
) : ViewModel() {

    private var queue: MutableList<ContentQuestion> = mutableListOf()
    private var totalCount = 0
    private var masteredCount = 0
    private var sessionCorrect = 0
    private var sessionAttempts = 0
    private var questionNumber = 0
    private var combo = 0

    /** Question ids known to have been answered wrong at least once (this session or before). */
    private var wrongIds: MutableSet<Int> = mutableSetOf()

    /** Rolling window of this session's most recent answer outcomes, oldest first. */
    private val recentOutcomes: MutableList<Boolean> = mutableListOf()

    private val _state = MutableStateFlow<QuizScreenState>(QuizScreenState.Loading)
    val state: StateFlow<QuizScreenState> = _state

    private val currentQuestionId = MutableStateFlow<Int?>(null)

    @OptIn(ExperimentalCoroutinesApi::class)
    val isBookmarked: StateFlow<Boolean> = currentQuestionId
        .flatMapLatest { id -> if (id == null) flowOf(false) else progressRepository.observeIsBookmarked(slug, id) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), false)

    init {
        viewModelScope.launch {
            loadQueue()
            showNext()
        }
    }

    private suspend fun loadQueue() {
        var questions = if (scope != null) {
            questionRepository.getQuestionsInRange(slug, scope.startId, scope.endId)
        } else {
            questionRepository.getAllQuestions(slug)
        }
        if (bookmarkedOnly) {
            val bookmarkedIds = progressRepository.getBookmarkedIds(slug)
            questions = questions.filter { it.id in bookmarkedIds }
        }
        if (wrongOnly) {
            val wrongIdsToRetry = progressRepository.getWrongIds(slug)
            questions = questions.filter { it.id in wrongIdsToRetry }
        }
        totalCount = questions.size

        val progress = progressRepository.getSubjectProgress(slug)
        val masteredIds = progress.filter { it.isMastered }.map { it.questionId }.toSet()
        wrongIds = progress.filter { it.attempts > 0 && !it.isMastered }.map { it.questionId }.toMutableSet()
        masteredCount = questions.count { it.id in masteredIds }
        questionNumber = 0
        // Sequential by id (already ordered from the repository) so the topic plays out in a
        // predictable order; wrong answers get reshuffled forward, not the whole deck upfront.
        queue = questions.filterNot { it.id in masteredIds }.toMutableList()
    }

    private fun showNext() {
        val next = queue.firstOrNull()
        _state.value = if (next == null) {
            QuizScreenState.Complete(masteredCount, totalCount, sessionCorrect, sessionAttempts)
        } else {
            questionNumber++
            currentQuestionId.value = next.id
            QuizScreenState.Question(
                question = next,
                questionNumber = questionNumber,
                masteredCount = masteredCount,
                totalCount = totalCount,
                sessionCorrect = sessionCorrect,
                sessionAttempts = sessionAttempts,
                combo = combo,
                wasWrongBefore = next.id in wrongIds,
                selectedIndex = null,
                isRevealed = false,
                recentOutcomes = recentOutcomes.toList(),
            )
        }
    }

    fun selectOption(index: Int) {
        val current = _state.value as? QuizScreenState.Question ?: return
        if (current.isRevealed) return
        soundPlayer.playTap()
        _state.value = current.copy(selectedIndex = index)
    }

    fun onCheck() {
        val current = _state.value as? QuizScreenState.Question ?: return
        if (current.isRevealed) return
        val selectedIndex = current.selectedIndex ?: return

        val isCorrect = selectedIndex == current.question.correctIndex
        sessionAttempts++
        if (isCorrect) {
            sessionCorrect++
            combo++
            soundPlayer.playCorrect()
        } else {
            combo = 0
            wrongIds += current.question.id
            soundPlayer.playIncorrect()
        }

        viewModelScope.launch {
            progressRepository.recordAnswer(slug, current.question.id, selectedIndex, isCorrect)
            aggregateRepository.refreshSubject(slug)
        }

        recentOutcomes.add(isCorrect)
        while (recentOutcomes.size > MAX_RECENT_OUTCOMES) recentOutcomes.removeAt(0)

        _state.value = current.copy(
            isRevealed = true,
            sessionCorrect = sessionCorrect,
            sessionAttempts = sessionAttempts,
            combo = combo,
            recentOutcomes = recentOutcomes.toList(),
        )
    }

    fun onContinue() {
        val current = _state.value as? QuizScreenState.Question ?: return
        if (!current.isRevealed) return

        val wasCorrect = current.selectedIndex == current.question.correctIndex
        if (queue.isNotEmpty()) queue.removeAt(0)

        if (wasCorrect) {
            masteredCount++
        } else {
            val insertIndex = minOf(REVIEW_INTERVAL, queue.size)
            queue.add(insertIndex, current.question)
        }

        if (queue.isEmpty()) soundPlayer.playComplete()
        showNext()
    }

    fun toggleBookmark() {
        val id = currentQuestionId.value ?: return
        val newValue = !isBookmarked.value
        viewModelScope.launch {
            progressRepository.setBookmarked(slug, id, newValue)
        }
    }

    fun resetProgress() {
        viewModelScope.launch {
            if (scope != null) {
                progressRepository.resetRange(slug, scope.startId, scope.endId)
            } else {
                progressRepository.resetSubject(slug)
            }
            aggregateRepository.refreshSubject(slug)
            recentOutcomes.clear()
            sessionCorrect = 0
            sessionAttempts = 0
            combo = 0
            loadQueue()
            showNext()
        }
    }

    companion object {
        /** How many other questions a missed one is spaced behind before it resurfaces. */
        private const val REVIEW_INTERVAL = 4

        /** How many recent answer outcomes the session dots strip shows. */
        private const val MAX_RECENT_OUTCOMES = 6
    }
}

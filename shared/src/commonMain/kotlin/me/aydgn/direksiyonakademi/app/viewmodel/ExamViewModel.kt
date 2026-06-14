package me.aydgn.direksiyonakademi.app.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import me.aydgn.direksiyonakademi.app.repository.ExamRepository
import me.aydgn.direksiyonakademi.app.repository.ProgressRepository
import me.aydgn.direksiyonakademi.app.repository.QuestionRepository
import me.aydgn.direksiyonakademi.db.Question

private const val EXAM_QUESTION_COUNT = 50
private const val EXAM_DURATION_SECONDS = 45 * 60

data class ExamUiState(
    val started: Boolean = false,
    val questions: List<Question> = emptyList(),
    val currentIndex: Int = 0,
    val selectedOption: Int = -1,
    val correctCount: Int = 0,
    val wrongCount: Int = 0,
    val remainingSeconds: Int = EXAM_DURATION_SECONDS,
    val finished: Boolean = false,
) {
    val currentQuestion: Question? get() = questions.getOrNull(currentIndex)
    val progress: Float get() = if (questions.isEmpty()) 0f else (currentIndex + 1).toFloat() / questions.size
    val totalQuestions: Int get() = questions.size
    val score: Int get() = if (totalQuestions > 0) (correctCount * 100) / totalQuestions else 0
}

class ExamViewModel(
    private val questionRepo: QuestionRepository,
    private val progressRepo: ProgressRepository,
    private val examRepo: ExamRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(ExamUiState())
    val state: StateFlow<ExamUiState> = _state

    fun startExam() {
        val questions = questionRepo.getRandom(EXAM_QUESTION_COUNT.toLong())
        _state.value = ExamUiState(started = true, questions = questions)
    }

    fun tickTimer() {
        val s = _state.value
        if (!s.started || s.finished) return
        val newTime = s.remainingSeconds - 1
        if (newTime <= 0) {
            finishExam()
        } else {
            _state.value = s.copy(remainingSeconds = newTime)
        }
    }

    fun selectOption(index: Int) {
        if (_state.value.finished) return
        _state.value = _state.value.copy(selectedOption = index)
    }

    fun nextQuestion() {
        val s = _state.value
        val question = s.currentQuestion ?: return
        if (s.selectedOption < 0) return

        val isCorrect = s.selectedOption.toLong() == question.correctOption
        progressRepo.recordAnswer(
            questionId = question.id,
            selectedOption = s.selectedOption.toLong(),
            isCorrect = isCorrect,
            sessionType = "exam",
        )

        val newCorrect = s.correctCount + if (isCorrect) 1 else 0
        val newWrong = s.wrongCount + if (!isCorrect) 1 else 0

        if (s.currentIndex + 1 >= s.questions.size) {
            _state.value = s.copy(correctCount = newCorrect, wrongCount = newWrong, finished = true)
            saveExamResult()
        } else {
            _state.value = s.copy(
                currentIndex = s.currentIndex + 1,
                selectedOption = -1,
                correctCount = newCorrect,
                wrongCount = newWrong,
            )
        }
    }

    fun finishExam() {
        val s = _state.value
        val unanswered = s.questions.size - s.currentIndex - (if (s.selectedOption >= 0) 1 else 0)
        _state.value = s.copy(
            finished = true,
            wrongCount = s.wrongCount + unanswered,
        )
        saveExamResult()
    }

    private fun saveExamResult() {
        val s = _state.value
        examRepo.saveResult(
            score = s.score,
            correct = s.correctCount,
            wrong = s.wrongCount,
            totalQuestions = s.totalQuestions,
        )
    }
}

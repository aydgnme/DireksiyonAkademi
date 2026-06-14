package me.aydgn.direksiyonakademi.app.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import me.aydgn.direksiyonakademi.app.repository.ProgressRepository
import me.aydgn.direksiyonakademi.app.repository.QuestionRepository
import me.aydgn.direksiyonakademi.db.Question

data class PracticeUiState(
    val questions: List<Question> = emptyList(),
    val currentIndex: Int = 0,
    val selectedOption: Int = -1,
    val answered: Boolean = false,
    val correctCount: Int = 0,
    val wrongCount: Int = 0,
    val finished: Boolean = false,
) {
    val currentQuestion: Question? get() = questions.getOrNull(currentIndex)
    val progress: Float get() = if (questions.isEmpty()) 0f else (currentIndex + 1).toFloat() / questions.size
    val totalQuestions: Int get() = questions.size
}

class PracticeViewModel(
    private val questionRepo: QuestionRepository,
    private val progressRepo: ProgressRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(PracticeUiState())
    val state: StateFlow<PracticeUiState> = _state

    fun loadQuestions(categoryId: String, count: Int = 10) {
        val questions = questionRepo.getRandomByCategory(categoryId, count.toLong())
        _state.value = PracticeUiState(questions = questions)
    }

    fun selectOption(index: Int) {
        if (_state.value.answered) return
        _state.value = _state.value.copy(selectedOption = index)
    }

    fun confirmAnswer() {
        val s = _state.value
        val question = s.currentQuestion ?: return
        if (s.selectedOption < 0 || s.answered) return

        val isCorrect = s.selectedOption.toLong() == question.correctOption

        progressRepo.recordAnswer(
            questionId = question.id,
            selectedOption = s.selectedOption.toLong(),
            isCorrect = isCorrect,
        )

        _state.value = s.copy(
            answered = true,
            correctCount = s.correctCount + if (isCorrect) 1 else 0,
            wrongCount = s.wrongCount + if (!isCorrect) 1 else 0,
        )
    }

    fun nextQuestion() {
        val s = _state.value
        if (s.currentIndex + 1 >= s.questions.size) {
            _state.value = s.copy(finished = true)
        } else {
            _state.value = s.copy(
                currentIndex = s.currentIndex + 1,
                selectedOption = -1,
                answered = false,
            )
        }
    }
}

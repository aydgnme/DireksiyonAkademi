package me.aydgn.direksiyonakademi.app.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import me.aydgn.direksiyonakademi.app.repository.CategoryAccuracy
import me.aydgn.direksiyonakademi.app.repository.ExamRepository
import me.aydgn.direksiyonakademi.app.repository.MistakeItem
import me.aydgn.direksiyonakademi.app.repository.ProgressRepository
import me.aydgn.direksiyonakademi.db.DailyStats
import me.aydgn.direksiyonakademi.db.ExamHistory

data class ProgressUiState(
    val totalAnswered: Long = 0,
    val overallAccuracy: Float = 0f,
    val streak: Long = 0,
    val categoryAccuracies: List<CategoryAccuracy> = emptyList(),
    val weeklyStats: List<DailyStats> = emptyList(),
    val examHistory: List<ExamHistory> = emptyList(),
    val totalExams: Long = 0,
    val activeMistakes: Long = 0,
    val resolvedMistakes: Long = 0,
    val mistakes: List<MistakeItem> = emptyList(),
)

class ProgressViewModel(
    private val progressRepo: ProgressRepository,
    private val examRepo: ExamRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(ProgressUiState())
    val state: StateFlow<ProgressUiState> = _state

    fun refresh() {
        _state.value = ProgressUiState(
            totalAnswered = progressRepo.totalAnswered(),
            overallAccuracy = progressRepo.overallAccuracy(),
            streak = progressRepo.currentStreak(),
            categoryAccuracies = progressRepo.categoryAccuracies(),
            weeklyStats = progressRepo.weeklyStats(),
            examHistory = examRepo.getRecent(5),
            totalExams = examRepo.totalExams(),
            activeMistakes = progressRepo.activeMistakeCount(),
            resolvedMistakes = progressRepo.resolvedMistakeCount(),
            mistakes = progressRepo.getMistakes(),
        )
    }
}

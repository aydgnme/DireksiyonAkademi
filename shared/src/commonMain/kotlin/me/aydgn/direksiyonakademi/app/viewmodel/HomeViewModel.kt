package me.aydgn.direksiyonakademi.app.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import me.aydgn.direksiyonakademi.app.repository.ProgressRepository
import me.aydgn.direksiyonakademi.app.repository.QuestionRepository
import me.aydgn.direksiyonakademi.db.Category

data class HomeUiState(
    val categories: List<Category> = emptyList(),
    val questionCounts: Map<String, Long> = emptyMap(),
    val categoryProgress: Map<String, Float> = emptyMap(),
    val totalAnswered: Long = 0,
    val overallAccuracy: Float = 0f,
    val streak: Long = 0,
    val todayAnswered: Long = 0,
    val dailyGoal: Long = 10,
)

class HomeViewModel(
    private val questionRepo: QuestionRepository,
    private val progressRepo: ProgressRepository,
    private val categoryProvider: () -> List<Category>,
) : ViewModel() {

    private val _state = MutableStateFlow(HomeUiState())
    val state: StateFlow<HomeUiState> = _state

    fun refresh() {
        val categories = categoryProvider()
        val counts = mutableMapOf<String, Long>()
        val progress = mutableMapOf<String, Float>()
        val accuracies = progressRepo.categoryAccuracies()

        categories.forEach { cat ->
            counts[cat.id] = questionRepo.countByCategory(cat.id)
            val accuracy = accuracies.find { it.categoryId == cat.id }
            progress[cat.id] = accuracy?.accuracy ?: 0f
        }

        val todayStats = progressRepo.todayStats()

        _state.value = HomeUiState(
            categories = categories,
            questionCounts = counts,
            categoryProgress = progress,
            totalAnswered = progressRepo.totalAnswered(),
            overallAccuracy = progressRepo.overallAccuracy(),
            streak = progressRepo.currentStreak(),
            todayAnswered = todayStats?.questionsAnswered ?: 0,
        )
    }
}

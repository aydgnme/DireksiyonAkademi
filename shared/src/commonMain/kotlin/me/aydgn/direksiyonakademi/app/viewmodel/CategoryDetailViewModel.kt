package me.aydgn.direksiyonakademi.app.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import me.aydgn.direksiyonakademi.app.repository.ProgressRepository
import me.aydgn.direksiyonakademi.app.repository.QuestionRepository
import me.aydgn.direksiyonakademi.db.DireksiyonAkademiDb

data class CategoryDetailUiState(
    val categoryId: String = "",
    val categoryTitle: String = "",
    val questionCount: Long = 0,
    val answeredCount: Long = 0,
    val accuracy: Float = 0f,
    val lessons: List<String> = emptyList(),
)

private val categoryLessons = mapOf(
    "traffic_environment" to listOf(
        "Trafik Isaretleri",
        "Yol Cizgileri ve Anlamlari",
        "Gecis Ustunlugu Kurallari",
        "Hiz Sinirlamalari",
        "Durakma ve Park Etme",
        "Kavsaklar ve Donemecler",
    ),
    "first_aid" to listOf(
        "Temel Ilk Yardim",
        "Kanamalarda Mudahale",
        "Kiriklarda Mudahale",
        "Suni Solunum ve Kalp Masaji",
    ),
    "vehicle_technical" to listOf(
        "Motor ve Parcalari",
        "Fren Sistemi",
        "Elektrik Sistemi",
        "Lastik ve Jant Bilgisi",
    ),
    "traffic_etiquette" to listOf(
        "Surus Adabi",
        "Yaya ve Bisiklet Onceligi",
        "Cevreye Duyarli Surus",
    ),
)

class CategoryDetailViewModel(
    private val db: DireksiyonAkademiDb,
    private val questionRepo: QuestionRepository,
    private val progressRepo: ProgressRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(CategoryDetailUiState())
    val state: StateFlow<CategoryDetailUiState> = _state

    fun load(categoryId: String) {
        if (_state.value.categoryId == categoryId) return

        val category = db.categoryQueries.selectById(categoryId).executeAsOneOrNull()
        val catAccuracies = progressRepo.categoryAccuracies()
        val catAccuracy = catAccuracies.find { it.categoryId == categoryId }

        _state.value = CategoryDetailUiState(
            categoryId = categoryId,
            categoryTitle = category?.title ?: categoryId,
            questionCount = questionRepo.countByCategory(categoryId),
            answeredCount = catAccuracy?.total ?: 0,
            accuracy = catAccuracy?.accuracy ?: 0f,
            lessons = categoryLessons[categoryId] ?: emptyList(),
        )
    }
}

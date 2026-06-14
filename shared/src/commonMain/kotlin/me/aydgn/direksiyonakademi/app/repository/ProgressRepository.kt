package me.aydgn.direksiyonakademi.app.repository

import kotlin.time.Clock
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import me.aydgn.direksiyonakademi.db.DireksiyonAkademiDb
import me.aydgn.direksiyonakademi.db.DailyStats
import me.aydgn.direksiyonakademi.db.UserAnswer

data class CategoryAccuracy(
    val categoryId: String,
    val total: Long,
    val correct: Long,
) {
    val accuracy: Float get() = if (total > 0) correct.toFloat() / total else 0f
}

data class MistakeItem(
    val answerId: Long,
    val questionId: Long,
    val questionText: String,
    val categoryId: String,
    val correctOption: Long,
    val selectedOption: Long,
)

class ProgressRepository(private val db: DireksiyonAkademiDb) {

    fun recordAnswer(
        questionId: Long,
        selectedOption: Long,
        isCorrect: Boolean,
        sessionType: String = "practice",
    ) {
        val now = currentTimeMillis()
        val todayStr = todayDateString()

        db.userProgressQueries.insertAnswer(
            questionId = questionId,
            selectedOption = selectedOption,
            isCorrect = if (isCorrect) 1L else 0L,
            answeredAt = now,
            sessionType = sessionType,
        )
        db.userProgressQueries.upsertDailyStats(
            date = todayStr,
            questionsAnswered = 1L,
            correctAnswers = if (isCorrect) 1L else 0L,
        )
    }

    fun totalAnswered(): Long =
        db.userProgressQueries.totalAnswered().executeAsOne()

    fun totalCorrect(): Long =
        db.userProgressQueries.totalCorrect().executeAsOne()

    fun overallAccuracy(): Float {
        val total = totalAnswered()
        if (total == 0L) return 0f
        return totalCorrect().toFloat() / total
    }

    fun categoryAccuracies(): List<CategoryAccuracy> =
        db.userProgressQueries.correctByCategory().executeAsList().map {
            CategoryAccuracy(it.categoryId, it.total, it.correct ?: 0L)
        }

    fun activeMistakeCount(): Long =
        db.userProgressQueries.selectActiveMistakeCount().executeAsOne()

    fun resolvedMistakeCount(): Long =
        db.userProgressQueries.selectResolvedMistakeCount().executeAsOne()

    fun getMistakes(): List<MistakeItem> =
        db.userProgressQueries.selectMistakes().executeAsList().map {
            MistakeItem(
                answerId = it.id,
                questionId = it.questionId,
                questionText = it.questionText,
                categoryId = it.categoryId,
                correctOption = it.correctOption,
                selectedOption = it.selectedOption,
            )
        }

    fun weeklyStats(): List<DailyStats> =
        db.userProgressQueries.selectWeeklyStats().executeAsList()

    fun todayStats(): DailyStats? =
        db.userProgressQueries.selectDailyStats(todayDateString()).executeAsOneOrNull()

    fun currentStreak(): Long =
        db.userProgressQueries.currentStreak().executeAsOne()
}

private fun currentTimeMillis(): Long = Clock.System.now().toEpochMilliseconds()

private fun todayDateString(): String {
    val now = Clock.System.now()
    val today = now.toLocalDateTime(TimeZone.currentSystemDefault()).date
    return today.toString()
}

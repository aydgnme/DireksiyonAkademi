package me.aydgn.direksiyonakademi.app.repository

import kotlin.time.Clock
import me.aydgn.direksiyonakademi.db.DireksiyonAkademiDb
import me.aydgn.direksiyonakademi.db.ExamHistory

class ExamRepository(private val db: DireksiyonAkademiDb) {

    fun saveResult(
        score: Int,
        correct: Int,
        wrong: Int,
        totalQuestions: Int,
    ) {
        val passed = score >= 70
        db.examHistoryQueries.insert(
            score = score.toLong(),
            correctCount = correct.toLong(),
            wrongCount = wrong.toLong(),
            totalQuestions = totalQuestions.toLong(),
            passed = if (passed) 1L else 0L,
            takenAt = Clock.System.now().toEpochMilliseconds(),
        )
    }

    fun getRecent(limit: Long = 5): List<ExamHistory> =
        db.examHistoryQueries.selectRecent(limit).executeAsList()

    fun totalExams(): Long =
        db.examHistoryQueries.count().executeAsOne()
}

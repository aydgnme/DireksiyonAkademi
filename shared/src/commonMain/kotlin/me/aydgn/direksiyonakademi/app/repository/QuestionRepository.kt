package me.aydgn.direksiyonakademi.app.repository

import me.aydgn.direksiyonakademi.db.DireksiyonAkademiDb
import me.aydgn.direksiyonakademi.db.Question

class QuestionRepository(private val db: DireksiyonAkademiDb) {

    fun getByCategory(categoryId: String): List<Question> =
        db.questionQueries.selectByCategory(categoryId).executeAsList()

    fun getById(id: Long): Question? =
        db.questionQueries.selectById(id).executeAsOneOrNull()

    fun getRandom(limit: Long): List<Question> =
        db.questionQueries.selectRandom(limit).executeAsList()

    fun getRandomByCategory(categoryId: String, limit: Long): List<Question> =
        db.questionQueries.selectRandomByCategory(categoryId, limit).executeAsList()

    fun countByCategory(categoryId: String): Long =
        db.questionQueries.countByCategory(categoryId).executeAsOne()

    fun totalCount(): Long =
        db.questionQueries.count().executeAsOne()
}

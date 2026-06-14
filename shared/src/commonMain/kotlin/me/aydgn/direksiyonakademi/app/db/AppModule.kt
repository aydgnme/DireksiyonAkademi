package me.aydgn.direksiyonakademi.app.db

import me.aydgn.direksiyonakademi.db.DireksiyonAkademiDb
import me.aydgn.direksiyonakademi.app.repository.ExamRepository
import me.aydgn.direksiyonakademi.app.repository.ProgressRepository
import me.aydgn.direksiyonakademi.app.repository.QuestionRepository

class AppModule(driverFactory: DatabaseDriverFactory) {
    val db: DireksiyonAkademiDb = DireksiyonAkademiDb(driverFactory.createDriver())
    val questionRepository = QuestionRepository(db)
    val progressRepository = ProgressRepository(db)
    val examRepository = ExamRepository(db)

    fun initialize() {
        seedDatabase(db)
    }
}

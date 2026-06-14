package me.aydgn.direksiyonakademi.app.db

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.native.NativeSqliteDriver
import me.aydgn.direksiyonakademi.db.DireksiyonAkademiDb

actual class DatabaseDriverFactory {
    actual fun createDriver(): SqlDriver {
        return NativeSqliteDriver(DireksiyonAkademiDb.Schema, "direksiyonakademi.db")
    }
}

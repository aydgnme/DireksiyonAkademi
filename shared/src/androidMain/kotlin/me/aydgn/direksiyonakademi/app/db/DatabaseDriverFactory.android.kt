package me.aydgn.direksiyonakademi.app.db

import android.content.Context
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import me.aydgn.direksiyonakademi.db.DireksiyonAkademiDb

actual class DatabaseDriverFactory(private val context: Context) {
    actual fun createDriver(): SqlDriver {
        return AndroidSqliteDriver(DireksiyonAkademiDb.Schema, context, "direksiyonakademi.db")
    }
}

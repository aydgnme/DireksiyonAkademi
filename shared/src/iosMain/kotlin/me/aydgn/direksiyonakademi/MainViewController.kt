package me.aydgn.direksiyonakademi

import androidx.compose.ui.window.ComposeUIViewController
import me.aydgn.direksiyonakademi.app.App
import me.aydgn.direksiyonakademi.app.db.AppModule
import me.aydgn.direksiyonakademi.app.db.DatabaseDriverFactory

fun MainViewController() = ComposeUIViewController {
    val appModule = AppModule(DatabaseDriverFactory())
    appModule.initialize()
    App(appModule)
}

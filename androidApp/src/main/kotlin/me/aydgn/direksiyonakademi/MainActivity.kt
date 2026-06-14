package me.aydgn.direksiyonakademi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import me.aydgn.direksiyonakademi.app.App
import me.aydgn.direksiyonakademi.app.db.AppModule
import me.aydgn.direksiyonakademi.app.db.DatabaseDriverFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        val appModule = AppModule(DatabaseDriverFactory(this))
        appModule.initialize()

        setContent {
            App(appModule)
        }
    }
}

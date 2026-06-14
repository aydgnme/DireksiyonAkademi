package me.aydgn.direksiyonakademi.app.navigation

sealed class AppRoute {
    data object Splash : AppRoute()
    data object Onboarding : AppRoute()
    data object Home : AppRoute()
    data class CategoryDetail(val categoryId: String = "traffic_environment") : AppRoute()
    data class LessonDetail(val categoryId: String, val lessonId: Int) : AppRoute()
    data class Practice(val categoryId: String) : AppRoute()
    data class PracticeResult(val correct: Int, val wrong: Int) : AppRoute()
    data object MockExam : AppRoute()
    data class ExamResult(val score: Int, val correct: Int, val wrong: Int) : AppRoute()
    data object Mistakes : AppRoute()
    data object Progress : AppRoute()

    val isMainTab: Boolean
        get() = this is Home || this is CategoryDetail || this is Progress
}

enum class MainTab(val route: String) {
    Home("home"),
    Lessons("lessons"),
    Practice("practice"),
    Exam("exam"),
    Progress("progress");
}

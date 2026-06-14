package me.aydgn.direksiyonakademi.app

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import me.aydgn.direksiyonakademi.app.db.AppModule
import me.aydgn.direksiyonakademi.app.navigation.AppRoute
import me.aydgn.direksiyonakademi.app.navigation.MainTab
import me.aydgn.direksiyonakademi.app.screens.CategoryDetailScreen
import me.aydgn.direksiyonakademi.app.screens.ExamResultScreen
import me.aydgn.direksiyonakademi.app.screens.HomeScreen
import me.aydgn.direksiyonakademi.app.screens.LessonDetailScreen
import me.aydgn.direksiyonakademi.app.screens.MistakesScreen
import me.aydgn.direksiyonakademi.app.screens.MockExamScreen
import me.aydgn.direksiyonakademi.app.screens.OnboardingScreen
import me.aydgn.direksiyonakademi.app.screens.PracticeResultScreen
import me.aydgn.direksiyonakademi.app.screens.PracticeScreen
import me.aydgn.direksiyonakademi.app.screens.ProgressScreen
import me.aydgn.direksiyonakademi.app.screens.SplashScreen
import me.aydgn.direksiyonakademi.app.theme.DireksiyonAkademiTheme
import me.aydgn.direksiyonakademi.app.ui.AppBottomNav
import me.aydgn.direksiyonakademi.app.ui.BottomNavItem
import me.aydgn.direksiyonakademi.app.viewmodel.CategoryDetailViewModel
import me.aydgn.direksiyonakademi.app.viewmodel.ExamViewModel
import me.aydgn.direksiyonakademi.app.viewmodel.HomeViewModel
import me.aydgn.direksiyonakademi.app.viewmodel.PracticeViewModel
import me.aydgn.direksiyonakademi.app.viewmodel.ProgressViewModel

private val bottomNavItems = listOf(
    BottomNavItem("Ana Sayfa", Icons.Filled.Home, MainTab.Home.route),
    BottomNavItem("Dersler", Icons.AutoMirrored.Filled.MenuBook, MainTab.Lessons.route),
    BottomNavItem("Sorular", Icons.Filled.Quiz, MainTab.Practice.route),
    BottomNavItem("Sinav", Icons.Filled.Timer, MainTab.Exam.route),
    BottomNavItem("Ilerleme", Icons.Filled.BarChart, MainTab.Progress.route),
)

private fun routeDepth(route: AppRoute): Int = when (route) {
    AppRoute.Splash -> 0
    AppRoute.Onboarding -> 1
    AppRoute.Home -> 2
    is AppRoute.CategoryDetail -> 3
    is AppRoute.LessonDetail -> 4
    is AppRoute.Practice -> 4
    is AppRoute.PracticeResult -> 5
    AppRoute.MockExam -> 3
    is AppRoute.ExamResult -> 4
    AppRoute.Mistakes -> 3
    AppRoute.Progress -> 2
}

@Composable
fun App(appModule: AppModule) {
    DireksiyonAkademiTheme {
        var route by remember { mutableStateOf<AppRoute>(AppRoute.Splash) }
        var previousRoute by remember { mutableStateOf<AppRoute>(AppRoute.Splash) }
        var selectedTab by remember { mutableStateOf(MainTab.Home.route) }

        val homeViewModel = remember {
            HomeViewModel(
                appModule.questionRepository,
                appModule.progressRepository,
                categoryProvider = { appModule.db.categoryQueries.selectAll().executeAsList() },
            )
        }
        val practiceViewModel = remember {
            PracticeViewModel(appModule.questionRepository, appModule.progressRepository)
        }
        val examViewModel = remember {
            ExamViewModel(appModule.questionRepository, appModule.progressRepository, appModule.examRepository)
        }
        val progressViewModel = remember {
            ProgressViewModel(appModule.progressRepository, appModule.examRepository)
        }
        val categoryDetailViewModel = remember {
            CategoryDetailViewModel(appModule.db, appModule.questionRepository, appModule.progressRepository)
        }

        val navigateTo: (AppRoute) -> Unit = { newRoute ->
            previousRoute = route
            route = newRoute
        }

        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            if (route.isMainTab) {
                Scaffold(
                    containerColor = MaterialTheme.colorScheme.background,
                    bottomBar = {
                        AppBottomNav(
                            items = bottomNavItems,
                            selectedRoute = selectedTab,
                            onSelect = { tab ->
                                selectedTab = tab
                                navigateTo(tabToRoute(tab, route))
                            }
                        )
                    }
                ) { padding ->
                    Box(modifier = Modifier.padding(padding)) {
                        AnimatedRouter(
                            route, previousRoute, navigateTo, { selectedTab = it },
                            homeViewModel, practiceViewModel, examViewModel, progressViewModel,
                            categoryDetailViewModel,
                        )
                    }
                }
            } else {
                AnimatedRouter(
                    route, previousRoute, navigateTo, { selectedTab = it },
                    homeViewModel, practiceViewModel, examViewModel, progressViewModel,
                    categoryDetailViewModel,
                )
            }
        }
    }
}

private fun tabToRoute(tab: String, current: AppRoute): AppRoute = when (tab) {
    MainTab.Home.route -> AppRoute.Home
    MainTab.Lessons.route -> if (current is AppRoute.CategoryDetail) current else AppRoute.CategoryDetail()
    MainTab.Practice.route -> AppRoute.Practice("traffic_environment")
    MainTab.Exam.route -> AppRoute.MockExam
    MainTab.Progress.route -> AppRoute.Progress
    else -> AppRoute.Home
}

@Composable
private fun AnimatedRouter(
    route: AppRoute,
    previousRoute: AppRoute,
    navigate: (AppRoute) -> Unit,
    selectTab: (String) -> Unit,
    homeVm: HomeViewModel,
    practiceVm: PracticeViewModel,
    examVm: ExamViewModel,
    progressVm: ProgressViewModel,
    categoryDetailVm: CategoryDetailViewModel,
) {
    val isForward = routeDepth(route) >= routeDepth(previousRoute)

    AnimatedContent(
        targetState = route,
        transitionSpec = {
            if (targetState.isMainTab && initialState.isMainTab) {
                fadeIn(tween(200)) togetherWith fadeOut(tween(200))
            } else if (isForward) {
                (slideInHorizontally(tween(300)) { it / 3 } + fadeIn(tween(300)))
                    .togetherWith(slideOutHorizontally(tween(300)) { -it / 3 } + fadeOut(tween(300)))
            } else {
                (slideInHorizontally(tween(300)) { -it / 3 } + fadeIn(tween(300)))
                    .togetherWith(slideOutHorizontally(tween(300)) { it / 3 } + fadeOut(tween(300)))
            }
        }
    ) { currentRoute ->
        AppRouter(currentRoute, navigate, selectTab, homeVm, practiceVm, examVm, progressVm, categoryDetailVm)
    }
}

@Composable
private fun AppRouter(
    route: AppRoute,
    navigate: (AppRoute) -> Unit,
    selectTab: (String) -> Unit,
    homeVm: HomeViewModel,
    practiceVm: PracticeViewModel,
    examVm: ExamViewModel,
    progressVm: ProgressViewModel,
    categoryDetailVm: CategoryDetailViewModel,
) {
    fun goHome() {
        selectTab(MainTab.Home.route)
        navigate(AppRoute.Home)
    }

    when (route) {
        AppRoute.Splash -> SplashScreen(
            onContinue = { navigate(AppRoute.Onboarding) }
        )

        AppRoute.Onboarding -> OnboardingScreen(
            onFinish = { goHome() }
        )

        AppRoute.Home -> {
            homeVm.refresh()
            val state by homeVm.state.collectAsState()
            HomeScreen(
                state = state,
                onCategory = { id ->
                    selectTab(MainTab.Lessons.route)
                    navigate(AppRoute.CategoryDetail(id))
                },
                onMockExam = { navigate(AppRoute.MockExam) },
                onMistakes = { navigate(AppRoute.Mistakes) },
                onProgress = {
                    selectTab(MainTab.Progress.route)
                    navigate(AppRoute.Progress)
                },
            )
        }

        is AppRoute.CategoryDetail -> {
            categoryDetailVm.load(route.categoryId)
            val state by categoryDetailVm.state.collectAsState()
            CategoryDetailScreen(
                state = state,
                onLesson = { lessonId -> navigate(AppRoute.LessonDetail(route.categoryId, lessonId)) },
                onPractice = { navigate(AppRoute.Practice(route.categoryId)) },
                onMistakes = { navigate(AppRoute.Mistakes) },
                onBack = { goHome() },
            )
        }

        is AppRoute.LessonDetail -> LessonDetailScreen(
            categoryId = route.categoryId,
            lessonId = route.lessonId,
            onPractice = { navigate(AppRoute.Practice(route.categoryId)) },
            onBack = { navigate(AppRoute.CategoryDetail(route.categoryId)) },
        )

        is AppRoute.Practice -> {
            practiceVm.loadQuestions(route.categoryId)
            val state by practiceVm.state.collectAsState()
            PracticeScreen(
                state = state,
                onSelectOption = { practiceVm.selectOption(it) },
                onConfirmAnswer = { practiceVm.confirmAnswer() },
                onNextQuestion = { practiceVm.nextQuestion() },
                onFinish = { navigate(AppRoute.PracticeResult(state.correctCount, state.wrongCount)) },
                onBack = { navigate(AppRoute.CategoryDetail(route.categoryId)) },
            )
        }

        is AppRoute.PracticeResult -> PracticeResultScreen(
            correct = route.correct,
            wrong = route.wrong,
            onRetryMistakes = { navigate(AppRoute.Mistakes) },
            onCategory = { navigate(AppRoute.CategoryDetail()) },
            onHome = { goHome() },
        )

        AppRoute.MockExam -> {
            val state by examVm.state.collectAsState()
            MockExamScreen(
                state = state,
                onStart = { examVm.startExam() },
                onSelectOption = { examVm.selectOption(it) },
                onNextQuestion = { examVm.nextQuestion() },
                onFinishEarly = { examVm.finishExam() },
                onFinish = { navigate(AppRoute.ExamResult(state.score, state.correctCount, state.wrongCount)) },
                onTick = { examVm.tickTimer() },
                onBack = { goHome() },
            )
        }

        is AppRoute.ExamResult -> ExamResultScreen(
            score = route.score,
            correct = route.correct,
            wrong = route.wrong,
            onMistakes = { navigate(AppRoute.Mistakes) },
            onRestart = { navigate(AppRoute.MockExam) },
            onHome = { goHome() },
        )

        AppRoute.Mistakes -> {
            progressVm.refresh()
            val state by progressVm.state.collectAsState()
            MistakesScreen(
                state = state,
                onPractice = { navigate(AppRoute.Practice("traffic_environment")) },
                onHome = { goHome() },
            )
        }

        AppRoute.Progress -> {
            progressVm.refresh()
            val state by progressVm.state.collectAsState()
            ProgressScreen(
                state = state,
                onHome = { goHome() },
                onCategory = {
                    selectTab(MainTab.Lessons.route)
                    navigate(AppRoute.CategoryDetail())
                },
            )
        }
    }
}

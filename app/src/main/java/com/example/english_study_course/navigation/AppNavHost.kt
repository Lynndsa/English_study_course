package com.example.english_study_course.navigation

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.english_study_course.auth.AuthRepository
import com.example.english_study_course.auth.LoginScreen
import com.example.english_study_course.auth.RegisterScreen
import com.example.english_study_course.screens.CardsScreen
import com.example.english_study_course.screens.GrammarScreen
import com.example.english_study_course.screens.HomeScreen
import com.example.english_study_course.screens.ProfileScreen
import com.example.english_study_course.screens.ResultScreen
import com.example.english_study_course.screens.ReviewScreen
import com.example.english_study_course.screens.StageScreen
import com.example.english_study_course.screens.StatsScreen
import com.example.english_study_course.screens.TestScreen

object Routes {
    const val LOGIN = "login"
    const val REGISTER = "register"

    // вкладки нижнего меню
    const val HOME = "home"
    const val REVIEW = "review"
    const val STATS = "stats"
    const val PROFILE = "profile"

    // этап и урок
    const val STAGE = "stage/{stageId}"
    const val CARDS = "lesson/{levelId}/cards"
    const val GRAMMAR = "lesson/{levelId}/grammar"
    const val TEST = "lesson/{levelId}/test"
    const val RESULT = "lesson/{levelId}/result/{correct}/{total}"

    fun stage(stageId: Int) = "stage/$stageId"
    fun cards(levelId: Int) = "lesson/$levelId/cards"
    fun grammar(levelId: Int) = "lesson/$levelId/grammar"
        fun test(levelId: Int) = "lesson/$levelId/test"
    fun result(levelId: Int, correct: Int, total: Int) = "lesson/$levelId/result/$correct/$total"
}

private data class TabItem(val route: String, val label: String, val icon: ImageVector)

private val tabs = listOf(
    TabItem(Routes.HOME, "Курс", Icons.Default.Home),
    TabItem(Routes.REVIEW, "Повторение", Icons.Default.Refresh),
    TabItem(Routes.STATS, "Статистика", Icons.Default.Star),
    TabItem(Routes.PROFILE, "Профиль", Icons.Default.Person)
)

private fun intArgs(vararg names: String) =
    names.map { name -> navArgument(name) { type = NavType.IntType } }

private fun NavBackStackEntry.int(name: String): Int = arguments?.getInt(name) ?: 0

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = Routes.LOGIN
) {
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    // нижнее меню видно только на четырёх главных экранах
    val showBottomBar = tabs.any { it.route == currentRoute }

    // выход из урока / возврат к списку уровней этапа
    val backToStage: () -> Unit = { navController.popBackStack(Routes.STAGE, inclusive = false) }

    Scaffold(
        modifier = modifier,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    tabs.forEach { tab ->
                        NavigationBarItem(
                            selected = currentRoute == tab.route,
                            onClick = {
                                navController.navigate(tab.route) {
                                    popUpTo(Routes.HOME) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Icon(tab.icon, contentDescription = null) },
                            label = { Text(tab.label) }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = startDestination,
            modifier = Modifier
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding)
        ) {
            composable(Routes.LOGIN) {
                LoginScreen(
                    onLoginSuccess = {
                        navController.navigate(Routes.HOME) {
                            popUpTo(Routes.LOGIN) { inclusive = true }
                        }
                    },
                    onRegisterClick = { navController.navigate(Routes.REGISTER) }
                )
            }

            composable(Routes.REGISTER) {
                RegisterScreen(
                    onBackToLogin = { navController.popBackStack() },
                    onRegistered = {
                        // TODO: позже здесь будет переход на экран подтверждения почты
                        navController.navigate(Routes.HOME) {
                            popUpTo(Routes.LOGIN) { inclusive = true }
                        }
                    }
                )
            }

            // ----- вкладки -----
            composable(Routes.HOME) {
                HomeScreen(onStageClick = { navController.navigate(Routes.stage(it)) })
            }
            composable(Routes.REVIEW) { ReviewScreen() }
            composable(Routes.STATS) { StatsScreen() }
            composable(Routes.PROFILE) {
                ProfileScreen(
                    onLogout = {
                        AuthRepository.logout()
                        navController.navigate(Routes.LOGIN) {
                            popUpTo(navController.graph.id) { inclusive = true }
                        }
                    }
                )
            }

            // ----- этап список уровней -----
            composable(Routes.STAGE, arguments = intArgs("stageId")) { entry ->
                StageScreen(
                    stageId = entry.int("stageId"),
                    onBack = { navController.popBackStack() },
                    onLevelClick = { levelId -> navController.navigate(Routes.cards(levelId)) }
                )
            }

            // ----- урок карточки -> грамматика -> тест -> результат -----
            composable(Routes.CARDS, arguments = intArgs("levelId")) { entry ->
                val levelId = entry.int("levelId")
                CardsScreen(
                    levelId = levelId,
                    onExit = backToStage,
                    onFinished = { navController.navigate(Routes.grammar(levelId)) }
                )
            }

            composable(Routes.GRAMMAR, arguments = intArgs("levelId")) { entry ->
                val levelId = entry.int("levelId")
                GrammarScreen(
                    levelId = levelId,
                    onExit = backToStage,
                    onNext = { navController.navigate(Routes.test(levelId)) }
                )
            }

            composable(Routes.TEST, arguments = intArgs("levelId")) { entry ->
                val levelId = entry.int("levelId")
                TestScreen(
                    levelId = levelId,
                    onExit = backToStage,
                    onFinished = { correct, total ->
                        // убираем шаги урока из стека: после результата "назад" ведёт к списку уровней
                        navController.navigate(Routes.result(levelId, correct, total)) {
                            popUpTo(Routes.STAGE) { inclusive = false }
                        }
                    }
                )
            }

            composable(
                Routes.RESULT,
                arguments = intArgs("levelId", "correct", "total")
            ) { entry ->
                val levelId = entry.int("levelId")
                ResultScreen(
                    levelId = levelId,
                    correct = entry.int("correct"),
                    total = entry.int("total"),
                    onNextLevel = {
                        navController.navigate(Routes.cards(levelId + 1)) {
                            popUpTo(Routes.STAGE) { inclusive = false }
                        }
                    },
                    onRetry = {
                        navController.navigate(Routes.cards(levelId)) {
                            popUpTo(Routes.STAGE) { inclusive = false }
                        }
                    },
                    onToLevels = backToStage
                )
            }
        }
    }
}
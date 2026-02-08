package com.example.languagegame.presentation.ui.navigation


import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.languagegame.presentation.ui.screens.game.GameScreen
import com.example.languagegame.presentation.ui.screens.language.DifficultyScreen
import com.example.languagegame.presentation.ui.screens.language.LanguageSelectionScreen
import com.example.languagegame.presentation.ui.screens.profile.ProfileScreen
import com.example.languagegame.presentation.ui.screens.profile.SettingsScreen
import com.example.languagegame.presentation.ui.screens.result.ResultScreen
import com.example.languagegame.presentation.ui.screens.result.StatisticsScreen
import com.example.languagegame.presentation.ui.screens.welcome.LoginScreen
import com.example.languagegame.presentation.ui.screens.welcome.WelcomeScreen
import com.example.languagegame.presentation.viewmodel.GameViewModel
import com.example.languagegame.presentation.viewmodel.MainViewModel

@Composable
fun AppNavigation(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = Screen.Welcome.route
) {
    val actions = remember(navController) { NavigationActions(navController) }

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(Screen.Welcome.route) {
            WelcomeScreen(
                navController = navController,
                onPlayClick = actions.navigateToLanguageSelection,
                onProfileClick = actions.navigateToProfile
            )
        }

        composable(Screen.Login.route) {
            LoginScreen(
                navController = navController,
                onLoginSuccess = actions.navigateToProfile
            )
        }

        composable(Screen.LanguageSelection.route) {
            LanguageSelectionScreen(navController = navController)
        }

        composable(
            route = Screen.Difficulty.route,
            arguments = listOf(
                navArgument("language") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val language = backStackEntry.arguments?.getString("language") ?: "en"
            DifficultyScreen(
                navController = navController,
                language = language
            )
        }

        composable(
            route = Screen.Game.route,
            arguments = listOf(
                navArgument("language") { type = NavType.StringType },
                navArgument("difficulty") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val language = backStackEntry.arguments?.getString("language") ?: "en"
            val difficulty = backStackEntry.arguments?.getString("difficulty") ?: "MEDIUM"

            val viewModel = hiltViewModel<GameViewModel>()
            GameScreen(
                navController = navController,
                viewModel = viewModel
            )
        }

        composable(
            route = Screen.Result.route,
            arguments = listOf(
                navArgument("score") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val score = backStackEntry.arguments?.getInt("score") ?: 0
            ResultScreen(
                navController = navController,
                score = score
            )
        }

        composable(Screen.Statistics.route) {
            StatisticsScreen(navController = navController)
        }

        composable(Screen.Profile.route) {
            ProfileScreen(
                navController = navController,
                viewModel = hiltViewModel<MainViewModel>()
            )
        }

        composable(Screen.Settings.route) {
            SettingsScreen(navController = navController)
        }
    }
}

class NavigationActions(private val navController: NavHostController) {
    fun navigateToLanguageSelection() {
        navController.navigate(Screen.LanguageSelection.route)
    }

    fun navigateToDifficulty(language: String) {
        navController.navigate(Screen.Difficulty.createRoute(language))
    }

    fun navigateToGame(language: String, difficulty: String) {
        navController.navigate(Screen.Game.createRoute(language, difficulty))
    }

    fun navigateToResult(score: Int) {
        navController.navigate(Screen.Result.createRoute(score))
    }

    fun navigateToStatistics() {
        navController.navigate(Screen.Statistics.route)
    }

    fun navigateToProfile() {
        navController.navigate(Screen.Profile.route)
    }

    fun navigateToSettings() {
        navController.navigate(Screen.Settings.route)
    }

    fun navigateToLogin() {
        navController.navigate(Screen.Login.route)
    }

    fun navigateBack() {
        navController.popBackStack()
    }
}
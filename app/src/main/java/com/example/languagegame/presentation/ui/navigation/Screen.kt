package com.example.languagegame.presentation.ui.navigation

sealed class Screen(val route: String) {
    object Welcome : Screen("welcome")
    object Login : Screen("login")
    object LanguageSelection : Screen("language_selection")
    object Difficulty : Screen("difficulty/{language}") {
        fun createRoute(language: String) = "difficulty/$language"
    }
    object Game : Screen("game/{language}/{difficulty}") {
        fun createRoute(language: String, difficulty: String) = "game/$language/$difficulty"
    }
    object Result : Screen("result/{score}") {
        fun createRoute(score: Int) = "result/$score"
    }
    object Statistics : Screen("statistics")
    object Profile : Screen("profile")
    object Settings : Screen("settings")
}
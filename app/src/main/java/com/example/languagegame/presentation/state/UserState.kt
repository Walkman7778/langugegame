package com.example.languagegame.presentation.state


data class UserState(
    val id: String = "",
    val name: String = "",
    val email: String = "",
    val selectedLanguage: String = "en",
    val avatarUrl: String? = null,
    val experience: Int = 0,
    val level: Int = 1,
    val coins: Int = 100,
    val isLoggedIn: Boolean = false,
    val isLoading: Boolean = false,
    val error: String? = null
) {
    val experienceToNextLevel: Int
        get() = level * 1000

    val experienceProgress: Float
        get() = if (experienceToNextLevel > 0) {
            (experience % experienceToNextLevel).toFloat() / experienceToNextLevel
        } else 0f
}
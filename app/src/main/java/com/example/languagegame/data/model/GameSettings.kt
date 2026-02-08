package com.example.languagegame.data.model


import com.example.languagegame.data.model.DifficultyLevel

data class GameSettings(
    val selectedLanguage: String = "en",
    val difficulty: DifficultyLevel = DifficultyLevel.MEDIUM,
    val hidePercentage: Int = 30,
    val timeLimitPerExercise: Int = 60,
    val enableHints: Boolean = true,
    val maxHints: Int = 3,
    val enableTimer: Boolean = true,
    val soundEnabled: Boolean = true,
    val vibrationEnabled: Boolean = true,
    val selectedCategories: List<String> = emptyList()
)
package com.example.languagegame.domain.model


data class Language(
    val code: String,
    val name: String,
    val nativeName: String? = null,
    val flagEmoji: String? = null,
    val flagIconUrl: String? = null,
    val isAvailable: Boolean = true,
    val difficultyLevel: Int = 1,
    val totalExercises: Int = 0,
    val categories: List<String> = emptyList(),
    val description: String? = null
)
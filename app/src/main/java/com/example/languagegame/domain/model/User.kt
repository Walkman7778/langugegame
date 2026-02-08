package com.example.languagegame.domain.model


data class User(
    val id: String,
    val username: String,
    val email: String,
    val profilePictureUrl: String? = null,
    val score: Int = 0,
    val level: Int = 1,
    val experience: Int = 0,
    val completedExercises: List<String> = emptyList(),
    val preferredLanguage: String = "English",
    val difficultyPreference: DifficultyLevel = DifficultyLevel.BEGINNER,
    val dailyStreak: Int = 0,
    val lastActiveDate: Long = System.currentTimeMillis(),
    val createdAt: Long = System.currentTimeMillis(),
    val isPremium: Boolean = false,
    val subscriptionEndDate: Long? = null
)
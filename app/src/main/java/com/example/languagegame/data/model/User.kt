package com.example.languagegame.data.model

import com.example.languagegame.data.local.entity.UserEntity
import com.example.languagegame.domain.model.User as DomainUser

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
    val difficultyPreference: String = "BEGINNER",
    val dailyStreak: Int = 0,
    val lastActiveDate: Long = System.currentTimeMillis(),
    val createdAt: Long = System.currentTimeMillis(),
    val isPremium: Boolean = false,
    val subscriptionEndDate: Long? = null
)

fun User.toDomain(): DomainUser {
    return DomainUser(
        id = this.id,
        username = this.username,
        email = this.email,
        profilePictureUrl = this.profilePictureUrl,
        score = this.score,
        level = this.level,
        experience = this.experience,
        completedExercises = this.completedExercises,
        preferredLanguage = this.preferredLanguage,
        difficultyPreference = com.example.languagegame.domain.model.DifficultyLevel.valueOf(this.difficultyPreference),
        dailyStreak = this.dailyStreak,
        lastActiveDate = this.lastActiveDate,
        createdAt = this.createdAt,
        isPremium = this.isPremium,
        subscriptionEndDate = this.subscriptionEndDate
    )
}

fun DomainUser.toData(): User {
    return User(
        id = this.id,
        username = this.username,
        email = this.email,
        profilePictureUrl = this.profilePictureUrl,
        score = this.score,
        level = this.level,
        experience = this.experience,
        completedExercises = this.completedExercises,
        preferredLanguage = this.preferredLanguage,
        difficultyPreference = this.difficultyPreference.name,
        dailyStreak = this.dailyStreak,
        lastActiveDate = this.lastActiveDate,
        createdAt = this.createdAt,
        isPremium = this.isPremium,
        subscriptionEndDate = this.subscriptionEndDate
    )
}

fun User.toEntity(): UserEntity {
    return UserEntity(
        id = this.id,
        name = this.username,
        email = this.email,
        selectedLanguage = this.preferredLanguage,
        avatarUrl = this.profilePictureUrl,
        experience = this.experience,
        level = this.level,
        coins = this.score,
        createdAt = this.createdAt,
        lastLogin = this.lastActiveDate
    )
}

fun UserEntity.toDomain(): DomainUser {
    return DomainUser(
        id = this.id,
        username = this.name,
        email = this.email ?: "",
        profilePictureUrl = this.avatarUrl,
        score = this.coins,
        level = this.level,
        experience = this.experience,
        completedExercises = emptyList(),
        preferredLanguage = this.selectedLanguage,
        difficultyPreference = com.example.languagegame.domain.model.DifficultyLevel.BEGINNER,
        dailyStreak = 0,
        lastActiveDate = this.lastLogin,
        createdAt = this.createdAt,
        isPremium = false,
        subscriptionEndDate = null
    )
}
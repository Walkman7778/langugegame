package com.example.languagegame.domain.repository


import kotlinx.coroutines.flow.Flow

interface UserRepository {
    suspend fun createUser(user: User)
    suspend fun getUserById(id: String): User?
    suspend fun getUserByEmail(email: String): User?
    suspend fun updateUser(user: User)
    suspend fun getCurrentUser(): User?
    suspend fun saveUserStats(stats: UserStats)
    fun getUserStatsByUserId(userId: String): Flow<List<UserStats>>
    suspend fun getUserStats(userId: String, language: String): UserStats?
    suspend fun updateUserStats(stats: UserStats)
    suspend fun logout()
}
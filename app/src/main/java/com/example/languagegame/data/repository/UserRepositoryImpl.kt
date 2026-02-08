package com.example.languagegame.data.repository


import com.example.languagegame.data.local.dao.UserDao
import com.example.languagegame.domain.model.User
import com.example.languagegame.domain.model.UserStats
import com.example.languagegame.domain.repository.UserRepository
import com.example.languagegame.utils.preferences.AppPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val userDao: UserDao,
    private val preferences: AppPreferences
) : UserRepository {

    override suspend fun createUser(user: User) {
        userDao.insertUser(user.toEntity())
        preferences.setCurrentUserId(user.id)
    }

    override suspend fun getUserById(id: String): User? {
        return userDao.getUserById(id)?.toDomain()
    }

    override suspend fun getUserByEmail(email: String): User? {
        return userDao.getUserByEmail(email)?.toDomain()
    }

    override suspend fun updateUser(user: User) {
        userDao.updateUser(user.toEntity())
    }

    override suspend fun getCurrentUser(): User? {
        val userId = preferences.getCurrentUserId()
        return userId?.let { getUserById(it) }
    }

    override suspend fun saveUserStats(stats: UserStats) {
        userDao.insertUserStats(stats.toEntity())
    }

    override fun getUserStatsByUserId(userId: String): Flow<List<UserStats>> {
        return userDao.getUserStatsByUserId(userId)
            .map { entities ->
                entities.map { it.toDomain() }
            }
    }

    override suspend fun getUserStats(userId: String, language: String): UserStats? {
        return userDao.getUserStats(userId, language)?.toDomain()
    }

    override suspend fun updateUserStats(stats: UserStats) {
        userDao.updateUserStats(stats.toEntity())
    }

    override suspend fun logout() {
        preferences.clear()
    }
}
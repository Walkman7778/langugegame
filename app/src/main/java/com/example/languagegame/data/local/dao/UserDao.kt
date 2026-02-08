package com.example.languagegame.data.local.dao


import androidx.room.*
import com.example.languagegame.data.local.entity.UserEntity
import com.example.languagegame.data.local.entity.UserStatsEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {

    // User operations
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: UserEntity)

    @Query("SELECT * FROM users WHERE id = :id")
    suspend fun getUserById(id: String): UserEntity?

    @Query("SELECT * FROM users WHERE email = :email")
    suspend fun getUserByEmail(email: String): UserEntity?

    @Update
    suspend fun updateUser(user: UserEntity)

    @Query("DELETE FROM users WHERE id = :id")
    suspend fun deleteUser(id: String)

    // UserStats operations
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUserStats(stats: UserStatsEntity)

    @Query("SELECT * FROM user_stats WHERE user_id = :userId AND language = :language")
    suspend fun getUserStats(userId: String, language: String): UserStatsEntity?

    @Query("SELECT * FROM user_stats WHERE user_id = :userId")
    fun getUserStatsByUserId(userId: String): Flow<List<UserStatsEntity>>

    @Update
    suspend fun updateUserStats(stats: UserStatsEntity)

    @Query("DELETE FROM user_stats WHERE user_id = :userId")
    suspend fun deleteUserStats(userId: String)

    @Query("SELECT SUM(total_score) FROM user_stats WHERE user_id = :userId")
    suspend fun getTotalScore(userId: String): Int?

    @Query("SELECT COUNT(DISTINCT language) FROM user_stats WHERE user_id = :userId")
    suspend fun getLanguagesLearnedCount(userId: String): Int?
}
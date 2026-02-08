package com.example.languagegame.data.local.dao


import androidx.room.*
import com.example.languagegame.data.local.entity.LanguageEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface LanguageDao {

    @Query("SELECT * FROM languages WHERE is_available = 1")
    fun getAvailableLanguages(): Flow<List<LanguageEntity>>

    @Query("SELECT * FROM languages WHERE code = :code")
    suspend fun getLanguageByCode(code: String): LanguageEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLanguage(language: LanguageEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLanguages(languages: List<LanguageEntity>)

    @Query("UPDATE languages SET exercises_count = :count WHERE code = :code")
    suspend fun updateExerciseCount(code: String, count: Int)

    @Query("DELETE FROM languages WHERE code = :code")
    suspend fun deleteLanguage(code: String)

    @Query("SELECT COUNT(*) FROM languages WHERE is_available = 1")
    suspend fun getAvailableLanguagesCount(): Int
}
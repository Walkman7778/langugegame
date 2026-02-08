package com.example.languagegame.data.local.dao


import androidx.room.*
import com.example.languagegame.data.local.entity.ExerciseEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ExerciseDao {

    @Query("SELECT * FROM exercises WHERE language = :language AND difficulty = :difficulty")
    fun getExercisesByLanguageAndDifficulty(language: String, difficulty: String): Flow<List<ExerciseEntity>>

    @Query("SELECT * FROM exercises WHERE language = :language AND difficulty = :difficulty ORDER BY RANDOM() LIMIT 1")
    suspend fun getRandomExercise(
        language: String,
        difficulty: String
    ): ExerciseEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertExercise(exercise: ExerciseEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertExercises(exercises: List<ExerciseEntity>)

    @Query("SELECT * FROM exercises WHERE id = :id")
    suspend fun getExerciseById(id: String): ExerciseEntity?

    @Query("SELECT COUNT(*) FROM exercises WHERE language = :language")
    suspend fun getExerciseCountByLanguage(language: String): Int

    @Query("DELETE FROM exercises WHERE language = :language")
    suspend fun deleteExercisesByLanguage(language: String)

    @Query("DELETE FROM exercises WHERE id = :id")
    suspend fun deleteExercise(id: String)

    @Query("SELECT DISTINCT category FROM exercises WHERE language = :language")
    fun getCategoriesByLanguage(language: String): Flow<List<String>>
}
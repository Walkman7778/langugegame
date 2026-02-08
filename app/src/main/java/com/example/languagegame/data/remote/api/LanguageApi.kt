package com.example.languagegame.data.remote.api


import com.example.languagegame.data.remote.dto.ExerciseDto
import com.example.languagegame.data.remote.dto.LanguageDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface LanguageApi {

    @GET("exercises")
    suspend fun getExercises(
        @Query("language") language: String,
        @Query("difficulty") difficulty: String? = null,
        @Query("category") category: String? = null,
        @Query("limit") limit: Int = 50,
        @Query("offset") offset: Int = 0
    ): Response<List<ExerciseDto>>

    @GET("exercises/random")
    suspend fun getRandomExercise(
        @Query("language") language: String,
        @Query("difficulty") difficulty: String? = null
    ): Response<ExerciseDto>

    @GET("languages")
    suspend fun getAvailableLanguages(): Response<List<LanguageDto>>

    @GET("exercises/categories")
    suspend fun getCategories(
        @Query("language") language: String
    ): Response<List<String>>

    @GET("translations")
    suspend fun getTranslation(
        @Query("text") text: String,
        @Query("source") source: String,
        @Query("target") target: String
    ): Response<String>
}
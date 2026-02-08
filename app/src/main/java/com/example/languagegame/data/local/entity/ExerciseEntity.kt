package com.example.languagegame.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "exercises")
data class ExerciseEntity(
    @PrimaryKey
    val id: String,
    val language: String,
    val difficulty: String,
    val originalText: String,
    val maskedText: String,
    val hiddenIndices: List<Int>,
    val possibleAnswers: List<String>?,
    val category: String,
    val subcategory: String?,
    val timeLimit: Int,
    val hintsAvailable: Int,
    val translations: Map<String, String>?,
    val tags: List<String>?,
    val author: String?,
    val source: String?,
    val createdAt: Long,
    val updatedAt: Long,
    val wordCount: Int,
    val characterCount: Int,
    val audioUrl: String?,
    val imageUrl: String?,
    val grammarPoints: List<String>?,
    val culturalNotes: List<String>?,
    val relatedExercises: List<String>?,
    val popularity: Double,
    val successRate: Double?,
    val averageTime: Int?
)
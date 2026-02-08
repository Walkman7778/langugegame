package com.example.languagegame.data.repository

import com.example.languagegame.data.local.entity.ExerciseEntity
import com.example.languagegame.domain.model.Exercise as DomainExercise

data class Exercise(
    val id: String,
    val language: String,
    val difficulty: String,
    val originalText: String,
    val maskedText: String,
    val hiddenIndices: List<Int>,
    val possibleAnswers: List<String>?,
    val category: String,
    val timeLimit: Int,
    val hintsAvailable: Int,
    val subcategory: String? = null,
    val translations: Map<String, String>? = null,
    val tags: List<String>? = null,
    val author: String? = null,
    val source: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val wordCount: Int = 0,
    val characterCount: Int = 0,
    val audioUrl: String? = null,
    val imageUrl: String? = null,
    val grammarPoints: List<String>? = null,
    val culturalNotes: List<String>? = null,
    val relatedExercises: List<String>? = null,
    val popularity: Double = 0.0,
    val successRate: Double? = null,
    val averageTime: Int? = null
)

fun Exercise.toEntity(): ExerciseEntity {
    return ExerciseEntity(
        id = this.id,
        language = this.language,
        difficulty = this.difficulty,
        originalText = this.originalText,
        maskedText = this.maskedText,
        hiddenIndices = this.hiddenIndices,
        possibleAnswers = this.possibleAnswers,
        category = this.category,
        subcategory = this.subcategory,
        timeLimit = this.timeLimit,
        hintsAvailable = this.hintsAvailable,
        translations = this.translations,
        tags = this.tags,
        author = this.author,
        source = this.source,
        createdAt = this.createdAt,
        updatedAt = this.updatedAt,
        wordCount = this.wordCount,
        characterCount = this.characterCount,
        audioUrl = this.audioUrl,
        imageUrl = this.imageUrl,
        grammarPoints = this.grammarPoints,
        culturalNotes = this.culturalNotes,
        relatedExercises = this.relatedExercises,
        popularity = this.popularity,
        successRate = this.successRate,
        averageTime = this.averageTime
    )
}

fun Exercise.toDomain(): DomainExercise {
    return DomainExercise(
        id = this.id,
        language = this.language,
        difficulty = this.difficulty,
        originalText = this.originalText,
        maskedText = this.maskedText,
        hiddenIndices = this.hiddenIndices,
        possibleAnswers = this.possibleAnswers,
        category = this.category,
        timeLimit = this.timeLimit,
        hintsAvailable = this.hintsAvailable,
        subcategory = this.subcategory,
        translations = this.translations,
        tags = this.tags,
        author = this.author,
        source = this.source,
        createdAt = this.createdAt,
        updatedAt = this.updatedAt,
        wordCount = this.wordCount,
        characterCount = this.characterCount,
        audioUrl = this.audioUrl,
        imageUrl = this.imageUrl,
        grammarPoints = this.grammarPoints,
        culturalNotes = this.culturalNotes,
        relatedExercises = this.relatedExercises,
        popularity = this.popularity,
        successRate = this.successRate,
        averageTime = this.averageTime
    )
}

fun ExerciseEntity.toData(): Exercise {
    return Exercise(
        id = this.id,
        language = this.language,
        difficulty = this.difficulty,
        originalText = this.originalText,
        maskedText = this.maskedText,
        hiddenIndices = this.hiddenIndices,
        possibleAnswers = this.possibleAnswers,
        category = this.category,
        subcategory = this.subcategory,
        timeLimit = this.timeLimit,
        hintsAvailable = this.hintsAvailable,
        translations = this.translations,
        tags = this.tags,
        author = this.author,
        source = this.source,
        createdAt = this.createdAt,
        updatedAt = this.updatedAt,
        wordCount = this.wordCount,
        characterCount = this.characterCount,
        audioUrl = this.audioUrl,
        imageUrl = this.imageUrl,
        grammarPoints = this.grammarPoints,
        culturalNotes = this.culturalNotes,
        relatedExercises = this.relatedExercises,
        popularity = this.popularity,
        successRate = this.successRate,
        averageTime = this.averageTime
    )
}

fun ExerciseEntity.toDomain(): DomainExercise = this.toData().toDomain()
fun DomainExercise.toData(): Exercise = Exercise(
    id = this.id,
    language = this.language,
    difficulty = this.difficulty,
    originalText = this.originalText,
    maskedText = this.maskedText,
    hiddenIndices = this.hiddenIndices,
    possibleAnswers = this.possibleAnswers,
    category = this.category,
    timeLimit = this.timeLimit,
    hintsAvailable = this.hintsAvailable,
    subcategory = this.subcategory,
    translations = this.translations,
    tags = this.tags,
    author = this.author,
    source = this.source,
    createdAt = this.createdAt,
    updatedAt = this.updatedAt,
    wordCount = this.wordCount,
    characterCount = this.characterCount,
    audioUrl = this.audioUrl,
    imageUrl = this.imageUrl,
    grammarPoints = this.grammarPoints,
    culturalNotes = this.culturalNotes,
    relatedExercises = this.relatedExercises,
    popularity = this.popularity,
    successRate = this.successRate,
    averageTime = this.averageTime
)
fun DomainExercise.toEntity(): ExerciseEntity = this.toData().toEntity()
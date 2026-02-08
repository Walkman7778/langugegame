package com.example.languagegame.data.remote.dto


import com.google.gson.annotations.SerializedName
import com.example.languagegame.data.local.entity.ExerciseEntity
import com.example.languagegame.data.model.DifficultyLevel
import com.example.languagegame.data.model.Exercise as DataExercise

data class ExerciseDto(
    @SerializedName("id") val id: String,
    @SerializedName("language") val language: String,
    @SerializedName("difficulty") val difficulty: String,
    @SerializedName("original_text") val originalText: String,
    @SerializedName("category") val category: String,
    @SerializedName("translations") val translations: Map<String, String>?,
    @SerializedName("hints") val hints: List<String>?,
    @SerializedName("tags") val tags: List<String>?
)

// Конвертация DTO -> Data модель (Exercise)
fun ExerciseDto.toData(): DataExercise {
    val maskedText = TextMasker.generateMaskedText(this.originalText)
    val hiddenIndices = TextMasker.generateHiddenIndices(this.originalText)

    return DataExercise(
        id = this.id,
        language = this.language,
        difficulty = this.difficulty,
        originalText = this.originalText,
        maskedText = maskedText,
        hiddenIndices = hiddenIndices,
        possibleAnswers = null,
        category = this.category,
        timeLimit = calculateTimeLimit(this.difficulty),
        hintsAvailable = calculateHintsAvailable(this.difficulty),
        translations = this.translations,
        tags = this.tags,
        // Остальные поля - значения по умолчанию
        subcategory = null,
        author = null,
        source = null,
        createdAt = System.currentTimeMillis(),
        updatedAt = System.currentTimeMillis(),
        wordCount = 0,
        characterCount = 0,
        audioUrl = null,
        imageUrl = null,
        grammarPoints = null,
        culturalNotes = null,
        relatedExercises = null,
        popularity = 0.0,
        successRate = null,
        averageTime = null
    )
}

// Функция для конвертации DTO -> Entity (использует toData)
fun ExerciseDto.toEntity(): ExerciseEntity {
    val dataExercise = this.toData()

    return ExerciseEntity(
        id = dataExercise.id,
        language = dataExercise.language,
        difficulty = dataExercise.difficulty,
        originalText = dataExercise.originalText,
        maskedText = dataExercise.maskedText,
        hiddenIndices = dataExercise.hiddenIndices,
        possibleAnswers = dataExercise.possibleAnswers,
        category = dataExercise.category,
        timeLimit = dataExercise.timeLimit,
        hintsAvailable = dataExercise.hintsAvailable,
        subcategory = dataExercise.subcategory,
        translations = dataExercise.translations,
        tags = dataExercise.tags,
        author = dataExercise.author,
        source = dataExercise.source,
        createdAt = dataExercise.createdAt,
        updatedAt = dataExercise.updatedAt,
        wordCount = dataExercise.wordCount,
        characterCount = dataExercise.characterCount,
        audioUrl = dataExercise.audioUrl,
        imageUrl = dataExercise.imageUrl,
        grammarPoints = dataExercise.grammarPoints,
        culturalNotes = dataExercise.culturalNotes,
        relatedExercises = dataExercise.relatedExercises,
        popularity = dataExercise.popularity,
        successRate = dataExercise.successRate,
        averageTime = dataExercise.averageTime
    )
}

// Вспомогательные функции
private fun calculateTimeLimit(difficulty: String): Int {
    return when (difficulty.uppercase()) {
        "EASY" -> 120
        "MEDIUM" -> 90
        "HARD" -> 60
        else -> 60
    }
}

private fun calculateHintsAvailable(difficulty: String): Int {
    return when (difficulty.uppercase()) {
        "EASY" -> 3
        "MEDIUM" -> 2
        "HARD" -> 1
        else -> 3
    }
}

object TextMasker {
    fun generateMaskedText(text: String): String {
        // Ваша логика маскирования
        return text.map { if (it.isLetter()) '_' else it }.joinToString("")
    }

    fun generateHiddenIndices(text: String): List<Int> {
        // Ваша логика определения индексов
        return text.indices.filter { text[it].isLetter() }.take(3)
    }
}
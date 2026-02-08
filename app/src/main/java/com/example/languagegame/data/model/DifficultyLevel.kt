package com.example.languagegame.data.model


enum class DifficultyLevel(
    val points: Int,
    val description: String
) {
    BEGINNER(points = 10, description = "Для начинающих"),
    EASY(points = 20, description = "Легкий уровень"),
    MEDIUM(points = 30, description = "Средний уровень"),
    HARD(points = 50, description = "Сложный уровень"),
    ADVANCED(points = 75, description = "Продвинутый уровень"),
    EXPERT(points = 100, description = "Экспертный уровень");

    companion object {
        fun fromString(value: String): DifficultyLevel {
            return try {
                valueOf(value.uppercase())
            } catch (e: IllegalArgumentException) {
                BEGINNER
            }
        }
    }
}
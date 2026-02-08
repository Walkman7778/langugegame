package com.example.languagegame.domain.model


/**
 * Уровень сложности упражнений в доменном слое
 * Отделен от Android фреймворков для тестируемости
 */
enum class DifficultyLevel {
    BEGINNER {
        override val description: String = "Уровень для начинающих"
        override val timeLimit: Int = 180
        override val hintsAvailable: Int = 5
        override val hidePercentage: Int = 10
        override val points: Int = 10
        override val colorHex: String = "#4CAF50" // зеленый
    },

    EASY {
        override val description: String = "Легкий уровень"
        override val timeLimit: Int = 120
        override val hintsAvailable: Int = 3
        override val hidePercentage: Int = 30
        override val points: Int = 20
        override val colorHex: String = "#8BC34A" // светло-зеленый
    },

    MEDIUM {
        override val description: String = "Средний уровень"
        override val timeLimit: Int = 90
        override val hintsAvailable: Int = 2
        override val hidePercentage: Int = 50
        override val points: Int = 30
        override val colorHex: String = "#FFC107" // желтый
    },

    HARD {
        override val description: String = "Сложный уровень"
        override val timeLimit: Int = 60
        override val hintsAvailable: Int = 1
        override val hidePercentage: Int = 70
        override val points: Int = 50
        override val colorHex: String = "#FF9800" // оранжевый
    },

    ADVANCED {
        override val description: String = "Продвинутый уровень"
        override val timeLimit: Int = 45
        override val hintsAvailable: Int = 0
        override val hidePercentage: Int = 80
        override val points: Int = 75
        override val colorHex: String = "#FF5722" // красно-оранжевый
    },

    EXPERT {
        override val description: String = "Экспертный уровень"
        override val timeLimit: Int = 30
        override val hintsAvailable: Int = 0
        override val hidePercentage: Int = 90
        override val points: Int = 100
        override val colorHex: String = "#F44336" // красный
    };

    abstract val description: String
    abstract val timeLimit: Int // в секундах
    abstract val hintsAvailable: Int // количество доступных подсказок
    abstract val hidePercentage: Int // процент скрытия текста (0-100)
    abstract val points: Int // очки за правильный ответ
    abstract val colorHex: String // цвет для отображения уровня

    companion object {
        /**
         * Получить DifficultyLevel по имени
         */
        fun fromName(name: String): DifficultyLevel {
            return try {
                valueOf(name.uppercase())
            } catch (e: IllegalArgumentException) {
                BEGINNER // значение по умолчанию
            }
        }

        /**
         * Получить следующий уровень сложности
         */
        fun DifficultyLevel.nextLevel(): DifficultyLevel? {
            return when (this) {
                BEGINNER -> EASY
                EASY -> MEDIUM
                MEDIUM -> HARD
                HARD -> ADVANCED
                ADVANCED -> EXPERT
                EXPERT -> null
            }
        }

        /**
         * Получить предыдущий уровень сложности
         */
        fun DifficultyLevel.previousLevel(): DifficultyLevel? {
            return when (this) {
                BEGINNER -> null
                EASY -> BEGINNER
                MEDIUM -> EASY
                HARD -> MEDIUM
                ADVANCED -> HARD
                EXPERT -> ADVANCED
            }
        }

        /**
         * Получить все уровни сложности в порядке возрастания
         */
        fun getAllLevels(): List<DifficultyLevel> {
            return listOf(BEGINNER, EASY, MEDIUM, HARD, ADVANCED, EXPERT)
        }

        /**
         * Получить рекомендуемый уровень на основе статистики
         */
        fun getRecommendedLevel(
            accuracy: Double,
            averageTime: Double,
            totalExercises: Int
        ): DifficultyLevel {
            return when {
                totalExercises < 5 -> BEGINNER
                accuracy > 80 && averageTime < timeLimitForAccuracy(accuracy) -> {
                    // Если высокая точность и быстрые ответы, повышаем уровень
                    when {
                        accuracy > 95 && averageTime < 30 -> ADVANCED
                        accuracy > 90 && averageTime < 45 -> HARD
                        accuracy > 85 && averageTime < 60 -> MEDIUM
                        else -> EASY
                    }
                }
                accuracy < 60 -> BEGINNER
                else -> MEDIUM
            }
        }

        private fun timeLimitForAccuracy(accuracy: Double): Double {
            return 120 - (accuracy / 100) * 90 // Чем выше точность, тем меньше времени требуется
        }
    }
}
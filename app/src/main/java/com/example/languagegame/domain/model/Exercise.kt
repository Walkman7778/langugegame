package com.example.languagegame.domain.model


import java.util.*

/**
 * Доменная модель упражнения для изучения языка
 * Содержит бизнес-логику и правила игры
 */
data class Exercise(
    // Основные поля
    val id: String,
    val language: String,
    val difficulty: String,
    val originalText: String,
    val maskedText: String,
    val hiddenIndices: List<Int>,
    val possibleAnswers: List<String>? = null,
    val category: String,

    // Настройки времени и подсказок
    val timeLimit: Int,
    val hintsAvailable: Int,

    // Дополнительная информация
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
) {
    /**
     * Вычисляемое свойство: количество скрытых слов
     */
    val hiddenWordsCount: Int
        get() = hiddenIndices.size

    /**
     * Вычисляемое свойство: процент скрытого текста
     */
    val hiddenPercentage: Float
        get() = if (wordCount > 0) {
            hiddenWordsCount.toFloat() / wordCount
        } else 0f

    /**
     * Вычисляемое свойство: время на каждое скрытое слово
     */
    val timePerHiddenWord: Float
        get() = if (hiddenWordsCount > 0) {
            timeLimit.toFloat() / hiddenWordsCount
        } else timeLimit.toFloat()

    /**
     * Проверка, содержит ли упражнение слово с заданным индексом
     */
    fun containsWordAtIndex(index: Int): Boolean {
        val words = originalText.split("\\s+".toRegex())
        return index in 0 until words.size
    }

    /**
     * Получение оригинального слова по индексу
     */
    fun getOriginalWordAtIndex(index: Int): String? {
        val words = originalText.split("\\s+".toRegex())
        return if (index in 0 until words.size) words[index] else null
    }

    /**
     * Получение маскированного слова по индексу
     */
    fun getMaskedWordAtIndex(index: Int): String? {
        val words = maskedText.split("\\s+".toRegex())
        return if (index in 0 until words.size) words[index] else null
    }

    /**
     * Проверка, является ли слово скрытым по индексу
     */
    fun isWordHidden(index: Int): Boolean {
        return hiddenIndices.contains(index)
    }

    /**
     * Получение правильного ответа для скрытого слова
     */
    fun getCorrectAnswerForHiddenIndex(hiddenIndex: Int): String? {
        if (!hiddenIndices.contains(hiddenIndex)) return null
        return getOriginalWordAtIndex(hiddenIndex)
    }

    /**
     * Проверка ответа пользователя
     */
    fun checkAnswer(hiddenIndex: Int, userAnswer: String): AnswerResult {
        val correctAnswer = getCorrectAnswerForHiddenIndex(hiddenIndex) ?:
        return AnswerResult.Invalid("Неверный индекс скрытого слова")

        val normalizedUserAnswer = userAnswer.trim().lowercase(Locale.getDefault())
        val normalizedCorrectAnswer = correctAnswer.trim().lowercase(Locale.getDefault())

        return when {
            normalizedUserAnswer == normalizedCorrectAnswer -> AnswerResult.Correct(correctAnswer)
            normalizedUserAnswer.isEmpty() -> AnswerResult.Empty
            else -> AnswerResult.Incorrect(userAnswer, correctAnswer)
        }
    }

    /**
     * Получение подсказки для скрытого слова
     */
    fun getHintForWord(hiddenIndex: Int, hintType: HintType): String? {
        val word = getCorrectAnswerForHiddenIndex(hiddenIndex) ?: return null

        return when (hintType) {
            HintType.FIRST_LETTER -> "Первая буква: ${word.firstOrNull()}"
            HintType.LAST_LETTER -> "Последняя буква: ${word.lastOrNull()}"
            HintType.WORD_LENGTH -> "Длина слова: ${word.length} букв"
            HintType.DEFINITION -> "Определение для слова"
            HintType.CONTEXT -> "Контекст: ..."
        }
    }

    /**
     * Создание копии упражнения с обновленным количеством подсказок
     */
    fun withUpdatedHints(newHintsAvailable: Int): Exercise {
        return this.copy(hintsAvailable = newHintsAvailable)
    }

    /**
     * Создание копии упражнения с обновленным временем
     */
    fun withUpdatedTime(newTimeLimit: Int): Exercise {
        return this.copy(timeLimit = newTimeLimit)
    }

    /**
     * Проверка валидности упражнения
     */
    fun isValid(): Boolean {
        return when {
            id.isBlank() -> false
            originalText.isBlank() -> false
            maskedText.isBlank() -> false
            language.isBlank() -> false
            category.isBlank() -> false
            timeLimit <= 0 -> false
            hintsAvailable < 0 -> false
            hiddenIndices.isEmpty() -> false
            else -> true
        }
    }

    companion object {
        /**
         * Создание тестового упражнения
         */
        fun createTestExercise(): Exercise {
            return Exercise(
                id = "test_exercise_${UUID.randomUUID()}",
                language = "en",
                difficulty = DifficultyLevel.MEDIUM.toString(),
                originalText = "The quick brown fox jumps over the lazy dog.",
                maskedText = "The quick brown ___ jumps over the lazy ___.",
                hiddenIndices = listOf(3, 7),
                possibleAnswers = listOf("fox", "dog", "cat", "rabbit"),
                category = "General",
                timeLimit = 60,
                hintsAvailable = 3,
                wordCount = 9,
                characterCount = 43
            )
        }

        /**
         * Создание упражнения из параметров
         */
        fun create(
            id: String,
            language: String,
            difficulty: DifficultyLevel,
            text: String,
            hiddenPercentage: Float = 0.3f
        ): Exercise {
            val words = text.split("\\s+".toRegex())
            val wordCount = words.size
            val hiddenCount = (wordCount * hiddenPercentage).toInt().coerceAtLeast(1)

            val hiddenIndices = (0 until wordCount)
                .shuffled()
                .take(hiddenCount)
                .sorted()

            val maskedWords = words.mapIndexed { index, word ->
                if (hiddenIndices.contains(index)) {
                    maskWord(word, difficulty)
                } else {
                    word
                }
            }

            val maskedText = maskedWords.joinToString(" ")

            val possibleAnswers = if (difficulty == DifficultyLevel.EASY) {
                hiddenIndices.map { words[it] }.shuffled()
            } else null

            return Exercise(
                id = id,
                language = language,
                difficulty = difficulty.toString(),
                originalText = text,
                maskedText = maskedText,
                hiddenIndices = hiddenIndices,
                possibleAnswers = possibleAnswers,
                category = "Custom",
                timeLimit = difficulty.timeLimit,
                hintsAvailable = difficulty.hintsAvailable,
                wordCount = wordCount,
                characterCount = text.length
            )
        }

        /**
         * Маскирование слова в зависимости от сложности
         */
        private fun maskWord(word: String, difficulty: DifficultyLevel): String {
            return when (difficulty) {
                DifficultyLevel.EASY -> {
                    if (word.length > 2) {
                        "${word.first()}${"_".repeat(word.length - 2)}${word.last()}"
                    } else {
                        "_".repeat(word.length)
                    }
                }
                DifficultyLevel.MEDIUM -> {
                    if (word.length > 4) {
                        val firstTwo = word.take(2)
                        val lastTwo = word.takeLast(2)
                        "$firstTwo${"_".repeat(word.length - 4)}$lastTwo"
                    } else {
                        "_".repeat(word.length)
                    }
                }
                DifficultyLevel.HARD -> {
                    "_".repeat(word.length)
                }

                DifficultyLevel.BEGINNER -> TODO()
                DifficultyLevel.ADVANCED -> TODO()
                DifficultyLevel.EXPERT -> TODO()
            }
        }
    }
}

/**
 * Типы подсказок
 */
enum class HintType {
    FIRST_LETTER,  // Первая буква
    LAST_LETTER,   // Последняя буква
    WORD_LENGTH,   // Длина слова
    DEFINITION,    // Определение
    CONTEXT        // Контекст
}

/**
 * Результат проверки ответа
 */
sealed class AnswerResult {
    data class Correct(val correctAnswer: String) : AnswerResult()
    data class Incorrect(val userAnswer: String, val correctAnswer: String) : AnswerResult()
    data class Invalid(val reason: String) : AnswerResult()
    object Empty : AnswerResult()
}

/**
 * Прогресс выполнения упражнения
 */
data class ExerciseProgress(
    val exerciseId: String,
    val currentWordIndex: Int = 0,
    val correctAnswers: Int = 0,
    val incorrectAnswers: Int = 0,
    val hintsUsed: Int = 0,
    val timeSpent: Int = 0,
    val userAnswers: Map<Int, String> = emptyMap()
) {
    val totalAnswers: Int
        get() = correctAnswers + incorrectAnswers

    val accuracy: Float
        get() = if (totalAnswers > 0) {
            correctAnswers.toFloat() / totalAnswers
        } else 0f

    val progressPercentage: Float
        get() = if (totalAnswers > 0) {
            totalAnswers.toFloat() / (totalAnswers + 1)
        } else 0f
}

/**
 * Результат выполнения упражнения
 */
data class ExerciseResult(
    val exerciseId: String,
    val score: Int,
    val correctAnswers: Int,
    val totalWords: Int,
    val timeSpent: Int,
    val hintsUsed: Int,
    val accuracy: Float,
    val stars: Int, // 0-3 звезды
    val completedAt: Long = System.currentTimeMillis()
) {
    companion object {
        /**
         * Расчет количества звезд на основе точности и времени
         */
        fun calculateStars(accuracy: Float, timeSpent: Int, timeLimit: Int): Int {
            val timeRatio = if (timeLimit > 0) {
                timeSpent.toFloat() / timeLimit
            } else 1f

            val combinedScore = accuracy * 0.7f + (1 - timeRatio) * 0.3f

            return when {
                combinedScore >= 0.9f -> 3
                combinedScore >= 0.7f -> 2
                combinedScore >= 0.5f -> 1
                else -> 0
            }
        }

        /**
         * Расчет очков
         */
        fun calculateScore(
            correctAnswers: Int,
            totalWords: Int,
            timeSpent: Int,
            timeLimit: Int,
            hintsUsed: Int,
            difficultyMultiplier: Float = 1.0f
        ): Int {
            val baseScore = correctAnswers * 100
            val timeBonus = ((timeLimit - timeSpent) * 10).coerceAtLeast(0)
            val hintPenalty = hintsUsed * 20

            return ((baseScore + timeBonus - hintPenalty) * difficultyMultiplier).toInt()
        }
    }

}
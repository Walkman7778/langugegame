package com.example.languagegame.utils.helpers


import com.example.languagegame.domain.model.DifficultyLevel
import com.example.languagegame.domain.model.Exercise
import java.util.*
import kotlin.random.Random

class ExerciseGenerator(
    private val textMasker: TextMasker = TextMasker()
) {

    private val sampleTexts = mapOf(
        "en" to listOf(
            "The quick brown fox jumps over the lazy dog.",
            "To be or not to be, that is the question.",
            "All that glitters is not gold.",
            "A journey of a thousand miles begins with a single step.",
            "Knowledge is power.",
            "Time is money.",
            "Practice makes perfect.",
            "Where there's a will, there's a way.",
            "Actions speak louder than words.",
            "Better late than never."
        ),
        "es" to listOf(
            "El rápido zorro marrón salta sobre el perro perezoso.",
            "Más vale tarde que nunca.",
            "Al que madruga, Dios le ayuda.",
            "No hay mal que por bien no venga.",
            "En boca cerrada no entran moscas."
        ),
        "fr" to listOf(
            "Le renard brun rapide saute par-dessus le chien paresseux.",
            "Mieux vaut tard que jamais.",
            "Petit à petit, l'oiseau fait son nid.",
            "Qui ne risque rien n'a rien.",
            "Après la pluie, le beau temps."
        ),
        "ru" to listOf(
            "Быстрая коричневая лиса прыгает через ленивую собаку.",
            "Лучше поздно, чем никогда.",
            "Утро вечера мудренее.",
            "Не откладывай на завтра то, что можно сделать сегодня.",
            "Век живи — век учись."
        )
    )

    fun generateExercise(
        language: String,
        difficulty: DifficultyLevel,
        text: String? = null
    ): Exercise {
        val originalText = text ?: getRandomText(language)
        val (maskedText, hiddenIndices) = textMasker.maskText(originalText, difficulty)
        val possibleAnswers = if (difficulty == DifficultyLevel.EASY) {
            getPossibleAnswers(originalText, hiddenIndices)
        } else null

        val timeLimit = when (difficulty) {
            DifficultyLevel.EASY -> 120
            DifficultyLevel.MEDIUM -> 90
            DifficultyLevel.HARD -> 60
        }

        return Exercise(
            id = generateExerciseId(language),
            language = language,
            difficulty = difficulty,
            originalText = originalText,
            maskedText = maskedText,
            hiddenIndices = hiddenIndices,
            possibleAnswers = possibleAnswers,
            category = getRandomCategory(),
            timeLimit = timeLimit,
            hintsAvailable = 3
        )
    }

    fun generateTestExercise(
        language: String,
        difficulty: DifficultyLevel
    ): Exercise {
        val testText = when (language) {
            "en" -> "This is a test exercise for learning English language."
            "es" -> "Este es un ejercicio de prueba para aprender español."
            "fr" -> "Ceci est un exercice test pour apprendre le français."
            "ru" -> "Это тестовое упражнение для изучения русского языка."
            else -> "Test exercise for language learning."
        }

        return generateExercise(language, difficulty, testText)
    }

    private fun getRandomText(language: String): String {
        return sampleTexts[language]?.random()
            ?: sampleTexts["en"]!!.random()
    }

    private fun getPossibleAnswers(
        text: String,
        hiddenIndices: List<Int>
    ): List<String> {
        val words = text.split(" ")
        val possibleAnswers = mutableListOf<String>()

        hiddenIndices.forEach { index ->
            if (index < words.size) {
                val correctWord = words[index]
                possibleAnswers.add(correctWord)

                // Добавляем неправильные варианты
                repeat(3) {
                    possibleAnswers.add(generateWrongAnswer(correctWord))
                }
            }
        }

        return possibleAnswers.shuffled()
    }

    private fun generateWrongAnswer(correctWord: String): String {
        // Простая генерация неправильного ответа
        return when {
            correctWord.length > 3 -> {
                val chars = correctWord.toCharArray()
                val index1 = Random.nextInt(chars.size)
                val index2 = Random.nextInt(chars.size)
                chars[index1] = chars[index2].also { chars[index2] = chars[index1] }
                String(chars)
            }
            else -> correctWord.reversed()
        }
    }

    private fun getRandomCategory(): String {
        val categories = listOf(
            "Общие фразы",
            "Путешествия",
            "Еда",
            "Бизнес",
            "Технологии"
        )
        return categories.random()
    }

    private fun generateExerciseId(language: String): String {
        return "${language}_${UUID.randomUUID().toString().substring(0, 8)}"
    }
}
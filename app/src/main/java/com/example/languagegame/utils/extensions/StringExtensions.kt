package com.example.languagegame.utils.extensions

import java.text.Normalizer
import java.util.regex.Pattern

fun String.normalizeForComparison(): String {
    // Удаляем диакритические знаки и приводим к нижнему регистру
    val normalized = Normalizer.normalize(this, Normalizer.Form.NFD)
    val pattern = Pattern.compile("\\p{InCombiningDiacriticalMarks}+")
    return pattern.matcher(normalized)
        .replaceAll("")
        .lowercase()
        .replace(Regex("[^a-zа-яё0-9\\s]"), "") // Удаляем специальные символы
}

fun String.maskLetters(maskChar: Char = '_', percentage: Float = 0.3f): Pair<String, List<Int>> {
    val words = this.split(" ")
    val hiddenIndices = mutableListOf<Int>()
    val maskedWords = mutableListOf<String>()

    words.forEachIndexed { index, word ->
        if (word.length > 2 && Math.random() < percentage) {
            hiddenIndices.add(index)

            val maskedWord = when {
                word.length <= 4 -> "${word.first()}${maskChar.toString().repeat(word.length - 1)}"
                else -> {
                    val visibleChars = (word.length * 0.3).toInt().coerceAtLeast(1)
                    val firstPart = word.take(visibleChars)
                    val lastPart = word.takeLast(visibleChars)
                    val middlePart = maskChar.toString().repeat(word.length - visibleChars * 2)
                    "$firstPart$middlePart$lastPart"
                }
            }
            maskedWords.add(maskedWord)
        } else {
            maskedWords.add(word)
        }
    }

    return Pair(maskedWords.joinToString(" "), hiddenIndices)
}

fun String.getWords(): List<String> {
    return this.split(Regex("\\s+")).filter { it.isNotBlank() }
}

fun String.isValidEmail(): Boolean {
    val emailRegex = Regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Z|a-z]{2,}\$")
    return emailRegex.matches(this)
}

fun String.capitalizeWords(): String {
    return this.split(" ").joinToString(" ") { word ->
        word.replaceFirstChar { it.uppercase() }
    }
}

fun String.levenshteinDistance(other: String): Int {
    val len1 = this.length
    val len2 = other.length
    val dp = Array(len1 + 1) { IntArray(len2 + 1) }

    for (i in 0..len1) {
        dp[i][0] = i
    }

    for (j in 0..len2) {
        dp[0][j] = j
    }

    for (i in 1..len1) {
        for (j in 1..len2) {
            val cost = if (this[i - 1] == other[j - 1]) 0 else 1
            dp[i][j] = minOf(
                dp[i - 1][j] + 1,      // deletion
                dp[i][j - 1] + 1,      // insertion
                dp[i - 1][j - 1] + cost // substitution
            )
        }
    }

    return dp[len1][len2]
}

fun String.similarity(other: String): Double {
    val maxLength = maxOf(this.length, other.length)
    return if (maxLength == 0) 1.0 else {
        val distance = this.levenshteinDistance(other)
        1.0 - distance.toDouble() / maxLength
    }
}
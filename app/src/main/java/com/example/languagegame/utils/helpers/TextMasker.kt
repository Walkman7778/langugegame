package com.example.languagegame.utils.helpers


import com.example.languagegame.domain.model.DifficultyLevel

class TextMasker {

    fun maskText(text: String, difficulty: DifficultyLevel): Pair<String, List<Int>> {
        return when (difficulty) {
            DifficultyLevel.EASY -> maskEasy(text)
            DifficultyLevel.MEDIUM -> maskMedium(text)
            DifficultyLevel.HARD -> maskHard(text)
        }
    }

    private fun maskEasy(text: String): Pair<String, List<Int>> {
        val words = text.split(" ")
        val hiddenIndices = mutableListOf<Int>()
        val maskedWords = mutableListOf<String>()

        words.forEachIndexed { index, word ->
            if (word.length > 3 && Math.random() < 0.3) {
                hiddenIndices.add(index)

                // Скрываем 30-50% букв в слове
                val hideCount = (word.length * (0.3 + Math.random() * 0.2)).toInt()
                val maskedWord = maskWordPartial(word, hideCount)
                maskedWords.add(maskedWord)
            } else {
                maskedWords.add(word)
            }
        }

        return Pair(maskedWords.joinToString(" "), hiddenIndices)
    }

    private fun maskMedium(text: String): Pair<String, List<Int>> {
        val words = text.split(" ")
        val hiddenIndices = mutableListOf<Int>()
        val maskedWords = mutableListOf<String>()

        words.forEachIndexed { index, word ->
            if (word.length > 2 && Math.random() < 0.5) {
                hiddenIndices.add(index)
                maskedWords.add("_".repeat(word.length))
            } else {
                maskedWords.add(word)
            }
        }

        return Pair(maskedWords.joinToString(" "), hiddenIndices)
    }

    private fun maskHard(text: String): Pair<String, List<Int>> {
        val sentences = text.split(". ")
        if (sentences.isEmpty()) return Pair(text, emptyList())

        // Скрываем 1-2 предложения
        val sentencesToHide = (1..2).random()
        val hiddenIndices = mutableListOf<Int>()
        val maskedSentences = mutableListOf<String>()

        sentences.forEachIndexed { index, sentence ->
            if (index < sentencesToHide) {
                hiddenIndices.add(index)
                // Скрываем 70% текста предложения
                val words = sentence.split(" ")
                val visibleWords = maxOf(1, (words.size * 0.3).toInt())
                val maskedSentence = words.take(visibleWords).joinToString(" ") + " " +
                        "_".repeat(words.size - visibleWords)
                maskedSentences.add(maskedSentence)
            } else {
                maskedSentences.add(sentence)
            }
        }

        return Pair(maskedSentences.joinToString(". "), hiddenIndices)
    }

    private fun maskWordPartial(word: String, hideCount: Int): String {
        val chars = word.toCharArray()
        val indices = (0 until word.length).shuffled().take(hideCount)

        indices.forEach { index ->
            chars[index] = '_'
        }

        return String(chars)
    }

    fun generateHint(text: String, hiddenIndices: List<Int>): String {
        val words = text.split(" ")
        if (hiddenIndices.isEmpty()) return ""

        val randomIndex = hiddenIndices.random()
        if (randomIndex >= words.size) return ""

        val hiddenWord = words[randomIndex]
        return when {
            hiddenWord.length <= 3 -> hiddenWord
            hiddenWord.length <= 6 -> {
                val firstTwo = hiddenWord.take(2)
                "$firstTwo${"_".repeat(hiddenWord.length - 2)}"
            }
            else -> {
                val firstThree = hiddenWord.take(3)
                "$firstThree${"_".repeat(hiddenWord.length - 3)}"
            }
        }
    }

    fun calculateSimilarity(answer1: String, answer2: String): Double {
        val normalized1 = answer1.lowercase().replace(Regex("[^a-zа-яё]"), "")
        val normalized2 = answer2.lowercase().replace(Regex("[^a-zа-яё]"), "")

        if (normalized1 == normalized2) return 1.0

        val maxLength = maxOf(normalized1.length, normalized2.length)
        if (maxLength == 0) return 0.0

        val distance = levenshteinDistance(normalized1, normalized2)
        return 1.0 - distance.toDouble() / maxLength
    }

    private fun levenshteinDistance(s1: String, s2: String): Int {
        val dp = Array(s1.length + 1) { IntArray(s2.length + 1) }

        for (i in 0..s1.length) dp[i][0] = i
        for (j in 0..s2.length) dp[0][j] = j

        for (i in 1..s1.length) {
            for (j in 1..s2.length) {
                val cost = if (s1[i - 1] == s2[j - 1]) 0 else 1
                dp[i][j] = minOf(
                    dp[i - 1][j] + 1,
                    dp[i][j - 1] + 1,
                    dp[i - 1][j - 1] + cost
                )
            }
        }

        return dp[s1.length][s2.length]
    }
}
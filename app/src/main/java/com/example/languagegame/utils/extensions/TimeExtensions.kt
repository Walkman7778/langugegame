package com.example.languagegame.utils.extensions

import java.text.SimpleDateFormat
import java.util.*
import java.util.concurrent.TimeUnit

fun Long.formatTime(): String {
    val hours = TimeUnit.MILLISECONDS.toHours(this)
    val minutes = TimeUnit.MILLISECONDS.toMinutes(this) - TimeUnit.HOURS.toMinutes(hours)
    val seconds = TimeUnit.MILLISECONDS.toSeconds(this) -
            TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(this))

    return if (hours > 0) {
        String.format("%02d:%02d:%02d", hours, minutes, seconds)
    } else {
        String.format("%02d:%02d", minutes, seconds)
    }
}

fun Long.formatDate(pattern: String = "dd.MM.yyyy HH:mm"): String {
    val date = Date(this)
    val formatter = SimpleDateFormat(pattern, Locale.getDefault())
    return formatter.format(date)
}

fun Long.toReadableTime(): String {
    val now = System.currentTimeMillis()
    val diff = now - this

    return when {
        diff < 60000 -> "только что" // меньше минуты
        diff < 3600000 -> {
            val minutes = TimeUnit.MILLISECONDS.toMinutes(diff)
            "$minutes ${getMinutesText(minutes)} назад"
        }
        diff < 86400000 -> {
            val hours = TimeUnit.MILLISECONDS.toHours(diff)
            "$hours ${getHoursText(hours)} назад"
        }
        diff < 604800000 -> {
            val days = TimeUnit.MILLISECONDS.toDays(diff)
            "$days ${getDaysText(days.toInt())} назад"
        }
        else -> this.formatDate("dd.MM.yyyy")
    }
}

private fun getMinutesText(minutes: Long): String {
    return when {
        minutes % 10 == 1L && minutes % 100 != 11L -> "минуту"
        minutes % 10 in 2..4 && minutes % 100 !in 12..14 -> "минуты"
        else -> "минут"
    }
}

private fun getHoursText(hours: Long): String {
    return when {
        hours % 10 == 1L && hours % 100 != 11L -> "час"
        hours % 10 in 2..4 && hours % 100 !in 12..14 -> "часа"
        else -> "часов"
    }
}

private fun getDaysText(days: Int): String {
    return when {
        days % 10 == 1 && days % 100 != 11 -> "день"
        days % 10 in 2..4 && days % 100 !in 12..14 -> "дня"
        else -> "дней"
    }
}

fun calculateTimeBonus(timeRemaining: Int, totalTime: Int): Int {
    if (totalTime <= 0) return 0
    val timeRatio = timeRemaining.toFloat() / totalTime
    return (timeRatio * 100).toInt().coerceIn(0, 100)
}

fun formatDuration(millis: Long): String {
    val days = TimeUnit.MILLISECONDS.toDays(millis)
    val hours = TimeUnit.MILLISECONDS.toHours(millis) - TimeUnit.DAYS.toHours(days)
    val minutes = TimeUnit.MILLISECONDS.toMinutes(millis) -
            TimeUnit.HOURS.toMinutes(TimeUnit.MILLISECONDS.toHours(millis))

    return buildString {
        if (days > 0) append("${days}д ")
        if (hours > 0) append("${hours}ч ")
        if (minutes > 0) append("${minutes}м")
        if (isEmpty()) append("0м")
    }.trim()
}
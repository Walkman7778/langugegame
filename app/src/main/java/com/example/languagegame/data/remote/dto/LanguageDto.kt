package com.example.languagegame.data.remote.dto

import com.google.gson.annotations.SerializedName

data class LanguageDto(
    @SerializedName("code")
    val code: String,

    @SerializedName("name")
    val name: String,

    @SerializedName("native_name")
    val nativeName: String? = null,

    @SerializedName("flag_emoji")
    val flagEmoji: String? = null,

    @SerializedName("flag_icon_url")
    val flagIconUrl: String? = null,

    @SerializedName("is_available")
    val isAvailable: Boolean = true,

    @SerializedName("difficulty_level")
    val difficultyLevel: Int = 1,

    @SerializedName("total_exercises")
    val totalExercises: Int = 0,

    @SerializedName("categories")
    val categories: List<String> = emptyList(),

    @SerializedName("description")
    val description: String? = null
)
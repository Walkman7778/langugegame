package com.example.languagegame.data.local.entity


import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ColumnInfo
@Entity(tableName = "languages")
data class LanguageEntity(
    @PrimaryKey
    val code: String,
    val name: String,
    val nativeName: String? = null,
    val flagEmoji: String? = null,
    val flagIconUrl: String? = null,
    val isAvailable: Boolean = true,
    val difficultyLevel: Int = 1,
    val totalExercises: Int = 0,
    val description: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
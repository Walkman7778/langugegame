package com.example.languagegame.data.local.entity


import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import androidx.room.ColumnInfo

@Entity(
    tableName = "user_stats",
    foreignKeys = [
        ForeignKey(
            entity = UserEntity::class,
            parentColumns = ["id"],
            childColumns = ["user_id"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class UserStatsEntity(
    @PrimaryKey val id: String,
    @ColumnInfo(name = "user_id") val userId: String,
    @ColumnInfo(name = "language") val language: String,
    @ColumnInfo(name = "total_exercises") val totalExercises: Int = 0,
    @ColumnInfo(name = "completed_exercises") val completedExercises: Int = 0,
    @ColumnInfo(name = "correct_answers") val correctAnswers: Int = 0,
    @ColumnInfo(name = "incorrect_answers") val incorrectAnswers: Int = 0,
    @ColumnInfo(name = "total_score") val totalScore: Int = 0,
    @ColumnInfo(name = "best_score") val bestScore: Int = 0,
    @ColumnInfo(name = "average_time") val averageTime: Double = 0.0,
    @ColumnInfo(name = "last_played") val lastPlayed: Long = System.currentTimeMillis()
)
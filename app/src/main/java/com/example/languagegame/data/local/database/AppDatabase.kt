package com.example.languagegame.data.local.database


import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.languagegame.data.local.dao.*
import com.example.languagegame.data.local.entity.*

@Database(
    entities = [
        ExerciseEntity::class,
        UserEntity::class,
        LanguageEntity::class  // Добавьте это
        // ... другие entities
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(LanguageConverters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun exerciseDao(): ExerciseDao
    abstract fun userDao(): UserDao
    abstract fun languageDao(): LanguageDao  // Добавьте это
    // ... другие DAO
}
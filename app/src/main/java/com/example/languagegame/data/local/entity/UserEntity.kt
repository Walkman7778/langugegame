package com.example.languagegame.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ColumnInfo

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val id: String,
    @ColumnInfo(name = "name") val name: String,
    @ColumnInfo(name = "email") val email: String?,
    @ColumnInfo(name = "selected_language") val selectedLanguage: String,
    @ColumnInfo(name = "avatar_url") val avatarUrl: String?,
    @ColumnInfo(name = "experience") val experience: Int = 0,
    @ColumnInfo(name = "level") val level: Int = 1,
    @ColumnInfo(name = "coins") val coins: Int = 100,
    @ColumnInfo(name = "created_at") val createdAt: Long = System.currentTimeMillis(),
    @ColumnInfo(name = "last_login") val lastLogin: Long = System.currentTimeMillis()
)
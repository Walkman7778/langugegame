package com.example.languagegame.di


import android.content.Context
import androidx.room.Room
import com.example.languagegame.data.local.database.AppDatabase
import com.example.languagegame.data.local.dao.ExerciseDao
import com.example.languagegame.data.local.dao.UserDao
import com.example.languagegame.data.local.dao.ProgressDao
import com.example.languagegame.data.local.dao.CategoryDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "language_game.db"
        )
            .addTypeConverter(com.example.languagegame.data.local.database.Converters())
            .fallbackToDestructiveMigration() // Разрешает удаление данных при миграции
            .build()
    }

    @Provides
    fun provideExerciseDao(appDatabase: AppDatabase): ExerciseDao {
        return appDatabase.exerciseDao()
    }

    @Provides
    fun provideUserDao(appDatabase: AppDatabase): UserDao {
        return appDatabase.userDao()
    }

    @Provides
    fun provideUserStatsDao(appDatabase: AppDatabase): UserStatsDao {
        return appDatabase.userStatsDao()
    }

    @Provides
    fun provideProgressDao(appDatabase: AppDatabase): ProgressDao {
        return appDatabase.progressDao()
    }

    @Provides
    fun provideCategoryDao(appDatabase: AppDatabase): CategoryDao {
        return appDatabase.categoryDao()
    }
}
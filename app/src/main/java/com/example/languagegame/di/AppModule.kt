package com.example.languagegame.di


import android.content.Context
import androidx.room.Room
import com.example.languagegame.data.local.database.AppDatabase
import com.example.languagegame.data.remote.api.LanguageApi
import com.example.languagegame.data.repository.ExerciseRepositoryImpl
import com.example.languagegame.data.repository.LanguageRepositoryImpl
import com.example.languagegame.data.repository.UserRepositoryImpl
import com.example.languagegame.domain.repository.ExerciseRepository
import com.example.languagegame.domain.repository.LanguageRepository
import com.example.languagegame.domain.repository.UserRepository
import com.example.languagegame.domain.usecase.*
import com.example.languagegame.utils.helpers.ExerciseGenerator
import com.example.languagegame.utils.helpers.ScoreCalculator
import com.example.languagegame.utils.helpers.TextMasker
import com.example.languagegame.utils.preferences.AppPreferences
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "language_game.db"
        )
            .fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor(HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            })
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://api.languagegame.com/")
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideLanguageApi(retrofit: Retrofit): LanguageApi {
        return retrofit.create(LanguageApi::class.java)
    }

    @Provides
    @Singleton
    fun provideExerciseRepository(
        database: AppDatabase,
        api: LanguageApi
    ): ExerciseRepository {
        return ExerciseRepositoryImpl(database.exerciseDao(), api)
    }

    @Provides
    @Singleton
    fun provideUserRepository(
        database: AppDatabase,
        preferences: AppPreferences
    ): UserRepository {
        return UserRepositoryImpl(database.userDao(), preferences)
    }

    @Provides
    @Singleton
    fun provideLanguageRepository(
        database: AppDatabase
    ): LanguageRepository {
        return LanguageRepositoryImpl(database.languageDao())
    }

    @Provides
    @Singleton
    fun provideGetExercisesUseCase(
        repository: ExerciseRepository
    ): GetExercisesUseCase {
        return GetExercisesUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideGenerateExerciseUseCase(
        repository: ExerciseRepository,
        generator: ExerciseGenerator
    ): GenerateExerciseUseCase {
        return GenerateExerciseUseCase(repository, generator)
    }

    @Provides
    @Singleton
    fun provideCalculateScoreUseCase(
        calculator: ScoreCalculator
    ): CalculateScoreUseCase {
        return CalculateScoreUseCase(calculator)
    }

    @Provides
    @Singleton
    fun provideUpdateStatsUseCase(
        repository: UserRepository
    ): UpdateStatsUseCase {
        return UpdateStatsUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideExerciseGenerator(
        masker: TextMasker
    ): ExerciseGenerator {
        return ExerciseGenerator(masker)
    }

    @Provides
    @Singleton
    fun provideTextMasker(): TextMasker {
        return TextMasker()
    }

    @Provides
    @Singleton
    fun provideScoreCalculator(): ScoreCalculator {
        return ScoreCalculator()
    }

    @Provides
    @Singleton
    fun provideAppPreferences(@ApplicationContext context: Context): AppPreferences {
        return AppPreferences(context)
    }
}
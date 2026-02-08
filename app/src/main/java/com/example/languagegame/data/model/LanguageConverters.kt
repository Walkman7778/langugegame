package com.example.languagegame.data.model

import com.example.languagegame.data.local.entity.LanguageEntity
import com.example.languagegame.data.remote.dto.LanguageDto
import com.example.languagegame.domain.model.Language as DomainLanguage

// Data -> Entity
fun Language.toEntity(): LanguageEntity {
    return LanguageEntity(
        code = this.code,
        name = this.name,
        nativeName = this.nativeName,
        flagEmoji = this.flagEmoji,
        flagIconUrl = this.flagIconUrl,
        isAvailable = this.isAvailable,
        difficultyLevel = this.difficultyLevel,
        totalExercises = this.totalExercises,
        description = this.description,
        createdAt = this.createdAt,
        updatedAt = this.updatedAt
    )
}

// Data -> Domain
fun Language.toDomain(): DomainLanguage {
    return DomainLanguage(
        code = this.code,
        name = this.name,
        nativeName = this.nativeName,
        flagEmoji = this.flagEmoji,
        flagIconUrl = this.flagIconUrl,
        isAvailable = this.isAvailable,
        difficultyLevel = this.difficultyLevel,
        totalExercises = this.totalExercises,
        categories = this.categories,
        description = this.description
    )
}

// Entity -> Data
fun LanguageEntity.toData(): Language {
    return Language(
        code = this.code,
        name = this.name,
        nativeName = this.nativeName,
        flagEmoji = this.flagEmoji,
        flagIconUrl = this.flagIconUrl,
        isAvailable = this.isAvailable,
        difficultyLevel = this.difficultyLevel,
        totalExercises = this.totalExercises,
        categories = emptyList(), // Entity не хранит categories
        description = this.description,
        createdAt = this.createdAt,
        updatedAt = this.updatedAt
    )
}

// DTO -> Data
fun LanguageDto.toData(): Language {
    return Language(
        code = this.code,
        name = this.name,
        nativeName = this.nativeName,
        flagEmoji = this.flagEmoji,
        flagIconUrl = this.flagIconUrl,
        isAvailable = this.isAvailable,
        difficultyLevel = this.difficultyLevel,
        totalExercises = this.totalExercises,
        categories = this.categories,
        description = this.description
    )
}

// Прямые преобразования
fun LanguageEntity.toDomain(): DomainLanguage = this.toData().toDomain()
fun DomainLanguage.toData(): Language = Language(
    code = this.code,
    name = this.name,
    nativeName = this.nativeName,
    flagEmoji = this.flagEmoji,
    flagIconUrl = this.flagIconUrl,
    isAvailable = this.isAvailable,
    difficultyLevel = this.difficultyLevel,
    totalExercises = this.totalExercises,
    categories = this.categories,
    description = this.description
)
fun DomainLanguage.toEntity(): LanguageEntity = this.toData().toEntity()
fun LanguageDto.toDomain(): DomainLanguage = this.toData().toDomain()
fun LanguageDto.toEntity(): LanguageEntity = this.toData().toEntity()
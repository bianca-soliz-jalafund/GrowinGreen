package com.example.finalproyect.data.mappers

import com.example.finalproyect.data.local.entities.UserEntity
import com.example.finalproyect.domain.entities.User

fun UserEntity.toDomain(): User {
    return User(
        uid = uid,
        email = email,
        username = username,
        profileImageUrl = profileImageUrl,
        totalPoints = totalPoints,
        createdAt = createdAt,
        lastSyncAt = lastSyncAt,
        wateringScore = wateringScore,
        fertilizingScore = fertilizingScore,
        pruningScore = pruningScore,
        socialScore = socialScore
    )
}

fun User.toEntity(): UserEntity {
    return UserEntity(
        uid = uid,
        email = email,
        username = username,
        profileImageUrl = profileImageUrl,
        totalPoints = totalPoints,
        createdAt = createdAt,
        lastSyncAt = lastSyncAt,
        wateringScore = wateringScore,
        fertilizingScore = fertilizingScore,
        pruningScore = pruningScore,
        socialScore = socialScore
    )
}


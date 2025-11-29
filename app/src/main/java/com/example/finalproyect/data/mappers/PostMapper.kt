package com.example.finalproyect.data.mappers

import com.example.finalproyect.data.local.entities.PostEntity
import com.example.finalproyect.domain.entities.Post

fun PostEntity.toDomain(): Post {
    return Post(
        id = id,
        userId = userId,
        username = username,
        userProfileImageUrl = userProfileImageUrl,
        content = content,
        imageUrl = imageUrl,
        likesCount = likesCount,
        isLikedByCurrentUser = isLikedByCurrentUser,
        createdAt = createdAt,
        lastSyncAt = lastSyncAt
    )
}

fun Post.toEntity(): PostEntity {
    return PostEntity(
        id = id,
        userId = userId,
        username = username,
        userProfileImageUrl = userProfileImageUrl,
        content = content,
        imageUrl = imageUrl,
        likesCount = likesCount,
        isLikedByCurrentUser = isLikedByCurrentUser,
        createdAt = createdAt,
        lastSyncAt = lastSyncAt
    )
}


package com.example.finalproyect.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "posts")
data class PostEntity(
    @PrimaryKey
    val id: String,
    val userId: String,
    val username: String,
    val userProfileImageUrl: String? = null,
    val content: String,
    val imageUrl: String? = null,
    val likesCount: Int = 0,
    val isLikedByCurrentUser: Boolean = false,
    val createdAt: Date = Date(),
    val lastSyncAt: Date = Date()
)


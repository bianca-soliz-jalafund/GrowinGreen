package com.example.finalproyect.domain.entities

data class Post(
    val id: String = "", // <-- Valor por defecto
    val userId: String = "", // <-- Valor por defecto
    val username: String = "", // <-- Valor por defecto
    val userProfileImageUrl: String? = null,
    val content: String = "", // <-- Valor por defecto
    val imageUrl: String? = null,
    val likesCount: Int = 0,
    val isLikedByCurrentUser: Boolean = false,
    val createdAt: java.util.Date = java.util.Date(),
    val lastSyncAt: java.util.Date = java.util.Date()
)


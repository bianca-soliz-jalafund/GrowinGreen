package com.example.finalproyect.domain.entities

data class User(
    val uid: String = "",
    val email: String = "",
    val username: String = "",
    val profileImageUrl: String? = null,
    val totalPoints: Long = 0,
    val createdAt: java.util.Date = java.util.Date(),
    val lastSyncAt: java.util.Date = java.util.Date(),
    val wateringScore: Long = 0,
    val fertilizingScore: Long = 0,
    val pruningScore: Long = 0,
    val socialScore: Long = 0
)

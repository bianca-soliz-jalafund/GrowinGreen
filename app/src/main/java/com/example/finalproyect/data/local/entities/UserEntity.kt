package com.example.finalproyect.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey
    val uid: String,
    val email: String,
    val username: String,
    val profileImageUrl: String? = null,
    val totalPoints: Long = 0,
    val createdAt: Date = Date(),
    val lastSyncAt: Date = Date(),
    val wateringScore: Long = 0,
    val fertilizingScore: Long = 0,
    val pruningScore: Long = 0,
    val socialScore: Long = 0
)


package com.example.finalproyect.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tasks")
data class TaskEntity(
    @PrimaryKey val id: String,
    val plantId: String,
    val userId: String,
    val type: String, // e.g., "water", "fertilize", "prune"
    val scheduledDate: Long,
    val completed: Boolean,
    val pointsAwarded: Int
)
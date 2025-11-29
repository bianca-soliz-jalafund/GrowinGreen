package com.example.finalproyect.domain.entities

data class Task(
    val id: String,
    val plantId: String,
    val userId: String,
    val type: String,
    val scheduledDate: Long,
    val completed: Boolean,
    val pointsAwarded: Int
)
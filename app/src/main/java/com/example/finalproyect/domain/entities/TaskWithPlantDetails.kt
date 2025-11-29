package com.example.finalproyect.domain.entities

data class TaskWithPlantDetails(
    val task: Task,
    val plantName: String,
    val plantImageUrl: String?
)
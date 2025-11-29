package com.example.finalproyect.data.mappers

import com.example.finalproyect.data.local.entities.TaskEntity
import com.example.finalproyect.domain.entities.Task
import com.example.finalproyect.data.local.dao.TaskWithPlantDetailsEntity
import com.example.finalproyect.domain.entities.TaskWithPlantDetails

fun TaskEntity.toDomain(): Task {
    return Task(
        id = id,
        plantId = plantId,
        userId = userId,
        type = type,
        scheduledDate = scheduledDate,
        completed = completed,
        pointsAwarded = pointsAwarded
    )
}

fun Task.toEntity(): TaskEntity {
    return TaskEntity(
        id = id,
        plantId = plantId,
        userId = userId,
        type = type,
        scheduledDate = scheduledDate,
        completed = completed,
        pointsAwarded = pointsAwarded
    )
}

fun TaskWithPlantDetailsEntity.toDomain(): TaskWithPlantDetails {
    return TaskWithPlantDetails(
        task = this.task.toDomain(),
        plantName = this.plantCustomName ?: this.plantCommonName,
        plantImageUrl = this.plantImageUrl
    )
}
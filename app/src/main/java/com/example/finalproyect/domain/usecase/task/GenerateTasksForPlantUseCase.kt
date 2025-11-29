package com.example.finalproyect.domain.usecase.task

import com.example.finalproyect.domain.entities.Plant
import com.example.finalproyect.domain.repository.TaskRepository
import com.example.finalproyect.domain.service.TaskGenerationService
import javax.inject.Inject

class GenerateTasksForPlantUseCase @Inject constructor(
    private val taskGenerationService: TaskGenerationService,
    private val taskRepository: TaskRepository
) {
    suspend operator fun invoke(plant: Plant, userId: String): Result<Unit> {
        return try {
            // <<< CAMBIO: Llamar a la nueva función >>>
            val tasksToCreate = taskGenerationService.generateRecurringTasksForPlant(plant, userId)

            tasksToCreate.forEach { task ->
                taskRepository.createTask(task)
            }
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
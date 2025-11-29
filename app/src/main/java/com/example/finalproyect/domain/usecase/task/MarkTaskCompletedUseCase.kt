package com.example.finalproyect.domain.usecase.task

import com.example.finalproyect.domain.repository.TaskRepository
import javax.inject.Inject

class MarkTaskCompletedUseCase @Inject constructor(
    private val taskRepository: TaskRepository
) {
    suspend operator fun invoke(taskId: String): Result<Unit> {
        return taskRepository.completeTask(taskId)
    }
}
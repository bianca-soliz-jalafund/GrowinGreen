package com.example.finalproyect.domain.usecase.task

import com.example.finalproyect.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetTasksForDateUseCase @Inject constructor(
    private val taskRepository: TaskRepository
) {
    operator fun invoke(userId: String, date: Long): Flow<List<com.example.finalproyect.domain.entities.Task>> {
        return taskRepository.getTasksByUserId(userId)
    }
}
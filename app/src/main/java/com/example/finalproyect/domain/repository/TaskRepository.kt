package com.example.finalproyect.domain.repository

import com.example.finalproyect.domain.entities.Plant
import com.example.finalproyect.domain.entities.Task
import com.example.finalproyect.domain.entities.TaskWithPlantDetails
import kotlinx.coroutines.flow.Flow

interface TaskRepository {
    fun getTasksByUserId(userId: String): Flow<List<Task>>
    fun getTasksWithPlantDetailsByUserId(userId: String): Flow<List<TaskWithPlantDetails>>
    suspend fun createTask(task: Task): Result<Unit>
    suspend fun updateTask(task: Task): Result<Unit>
    suspend fun completeTask(taskId: String): Result<Unit>
    suspend fun deleteTask(taskId: String): Result<Unit>
    fun getTasksWithDetailsByDateRange(userId: String, startTime: Long, endTime: Long): Flow<List<TaskWithPlantDetails>>
    suspend fun getIncompleteTasksCountForDay(userId: String, startTime: Long, endTime: Long): Int
}
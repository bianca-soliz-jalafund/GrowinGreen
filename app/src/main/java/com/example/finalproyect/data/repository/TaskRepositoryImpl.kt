package com.example.finalproyect.data.repository

import com.example.finalproyect.data.local.datasource.TaskLocalDataSource
import com.example.finalproyect.domain.entities.Plant
import com.example.finalproyect.domain.entities.Task
import com.example.finalproyect.domain.entities.TaskWithPlantDetails
import com.example.finalproyect.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class TaskRepositoryImpl @Inject constructor(
    private val taskLocalDataSource: TaskLocalDataSource
) : TaskRepository {

   override fun getTasksWithDetailsByDateRange(userId: String, startTime: Long, endTime: Long): Flow<List<TaskWithPlantDetails>> {
       return taskLocalDataSource.getTasksWithDetailsByDateRange(userId, startTime, endTime)
   }

   override suspend fun getIncompleteTasksCountForDay(userId: String, startTime: Long, endTime: Long): Int {
       return taskLocalDataSource.getIncompleteTasksCountForDay(userId, startTime, endTime)
   }


    override fun getTasksByUserId(userId: String): Flow<List<Task>> {
        return taskLocalDataSource.getTasksByUserId(userId)
    }

    override fun getTasksWithPlantDetailsByUserId(userId: String): Flow<List<TaskWithPlantDetails>> {
        return taskLocalDataSource.getTasksWithPlantDetailsByUserId(userId)
    }

    override suspend fun createTask(task: Task): Result<Unit> {
        return try {
            taskLocalDataSource.createTask(task)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun updateTask(task: Task): Result<Unit> {
        return try {
            taskLocalDataSource.updateTask(task)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun completeTask(taskId: String): Result<Unit> {
        return try {
            taskLocalDataSource.completeTask(taskId)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun deleteTask(taskId: String): Result<Unit> {
        return try {
            taskLocalDataSource.deleteTask(taskId)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

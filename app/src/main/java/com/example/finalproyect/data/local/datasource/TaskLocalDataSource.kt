package com.example.finalproyect.data.local.datasource

import com.example.finalproyect.data.local.dao.TaskDao
import com.example.finalproyect.data.mappers.toDomain
import com.example.finalproyect.data.mappers.toEntity
import com.example.finalproyect.domain.entities.Task
import com.example.finalproyect.domain.entities.TaskWithPlantDetails
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class TaskLocalDataSource @Inject constructor(
    private val taskDao: TaskDao
) {
    suspend fun createTask(task: Task) {
        taskDao.insertTask(task.toEntity())
    }

    suspend fun updateTask(task: Task) {
        taskDao.updateTask(task.toEntity())
    }

    fun getTasksWithPlantDetailsByUserId(userId: String): Flow<List<TaskWithPlantDetails>> {
        return taskDao.getTasksWithPlantDetailsByUserId(userId).map { list ->
            list.map { it.toDomain() }
        }
    }

    suspend fun completeTask(taskId: String) {
        taskDao.setTaskCompleted(taskId)
    }

    suspend fun deleteTask(taskId: String) {
        val taskEntity = taskDao.getTaskById(taskId).firstOrNull()
        taskEntity?.let { taskDao.deleteTask(it) }
    }

    fun getTasksByUserId(userId: String): Flow<List<Task>> {
        return taskDao.getTasksByUserId(userId).map { taskEntities ->
            taskEntities.map { it.toDomain() }
        }
    }

    fun getTaskById(taskId: String): Flow<Task?> {
        return taskDao.getTaskById(taskId).map { it?.toDomain() }
    }

    fun getTasksWithDetailsByDateRange(userId: String, startTime: Long, endTime: Long): Flow<List<TaskWithPlantDetails>> {
        return taskDao.getTasksWithDetailsByDateRange(userId, startTime, endTime).map { list ->
            list.map { it.toDomain() }
        }
    }

    suspend fun getIncompleteTasksCountForDay(userId: String, startTime: Long, endTime: Long): Int {
        return taskDao.getIncompleteTasksCountForDay(userId, startTime, endTime)
    }
}
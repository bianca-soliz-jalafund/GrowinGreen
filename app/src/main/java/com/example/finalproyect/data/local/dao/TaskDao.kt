package com.example.finalproyect.data.local.dao

import androidx.room.*
import com.example.finalproyect.data.local.entities.TaskEntity
import kotlinx.coroutines.flow.Flow

data class TaskWithPlantDetailsEntity(
    @Embedded val task: TaskEntity,
    val plantCustomName: String?,
    val plantCommonName: String,
    val plantImageUrl: String?
)

@Dao
interface TaskDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: TaskEntity)

    @Transaction
    @Query("""
        SELECT 
            t.*, 
            p.customName AS plantCustomName, 
            p.commonName AS plantCommonName, 
            p.imageUrl AS plantImageUrl
        FROM tasks AS t
        INNER JOIN plants AS p ON t.plantId = p.id
        WHERE t.userId = :userId AND t.scheduledDate BETWEEN :startTime AND :endTime
        ORDER BY t.scheduledDate ASC
    """)
    fun getTasksWithDetailsByDateRange(userId: String, startTime: Long, endTime: Long): Flow<List<TaskWithPlantDetailsEntity>>

    // <<< NUEVA FUNCIÓN PARA CONTAR TAREAS PENDIENTES DE UN DÍA >>>
    @Query("SELECT COUNT(id) FROM tasks WHERE userId = :userId AND completed = 0 AND scheduledDate BETWEEN :startTime AND :endTime")
    suspend fun getIncompleteTasksCountForDay(userId: String, startTime: Long, endTime: Long): Int

    @Query("SELECT * FROM tasks WHERE userId = :userId ORDER BY scheduledDate ASC")
    fun getTasksByUserId(userId: String): Flow<List<TaskEntity>>

    @Transaction
    @Query("""
        SELECT 
            t.*, 
            p.customName AS plantCustomName, 
            p.commonName AS plantCommonName, 
            p.imageUrl AS plantImageUrl
        FROM tasks AS t
        INNER JOIN plants AS p ON t.plantId = p.id
        WHERE t.userId = :userId
        ORDER BY t.scheduledDate ASC
    """)
    fun getTasksWithPlantDetailsByUserId(userId: String): Flow<List<TaskWithPlantDetailsEntity>>

    @Query("SELECT * FROM tasks WHERE id = :taskId")
    fun getTaskById(taskId: String): Flow<TaskEntity?>

    @Update
    suspend fun updateTask(task: TaskEntity)

    @Delete
    suspend fun deleteTask(task: TaskEntity)

    @Query("SELECT * FROM tasks WHERE userId = :userId AND completed = 0 ORDER BY scheduledDate ASC")
    fun getPendingTasksByUserId(userId: String): Flow<List<TaskEntity>>

    @Query("SELECT * FROM tasks WHERE userId = :userId AND scheduledDate BETWEEN :startTime AND :endTime ORDER BY scheduledDate ASC")
    fun getTasksByDateRange(userId: String, startTime: Long, endTime: Long): Flow<List<TaskEntity>>

    @Query("UPDATE tasks SET completed = 1 WHERE id = :taskId")
    suspend fun setTaskCompleted(taskId: String)

}

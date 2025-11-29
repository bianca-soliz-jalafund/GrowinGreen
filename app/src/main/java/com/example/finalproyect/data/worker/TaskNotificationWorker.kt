package com.example.finalproyect.data.worker

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.finalproyect.domain.repository.TaskRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import kotlinx.coroutines.flow.first

class TaskNotificationWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted workerParams: WorkerParameters,
    private val taskRepository: TaskRepository
) : CoroutineWorker(context, workerParams) {

    override suspend fun doWork(): Result {
        return try {
            val userId = inputData.getString("userId") ?: return Result.failure()
            val currentTime = System.currentTimeMillis()
            val startOfDay = currentTime - (currentTime % (24 * 60 * 60 * 1000))
            val endOfDay = startOfDay + (24 * 60 * 60 * 1000)

            val tasks = taskRepository.getTasksByUserId(userId).first()
            val todayTasks = tasks.filter { task ->
                task.scheduledDate >= startOfDay && task.scheduledDate <= endOfDay && !task.completed
            }

            if (todayTasks.isNotEmpty()) {
                val firstTask = todayTasks.first()
                // TODO: Show notification
                // NotificationHelper.showTaskNotification(applicationContext, firstTask)
            }

            Result.success()
        } catch (e: Exception) {
            Result.failure()
        }
    }
}
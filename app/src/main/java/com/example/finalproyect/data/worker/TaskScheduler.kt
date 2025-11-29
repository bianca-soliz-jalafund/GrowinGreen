package com.example.finalproyect.data.worker

import android.content.Context
import androidx.work.*
import dagger.hilt.android.qualifiers.ApplicationContext
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TaskScheduler @Inject constructor(
    @ApplicationContext private val context: Context
) {
    
    private val workManager = WorkManager.getInstance(context)
    
    fun scheduleDailyTaskReminders(userId: String) {
        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.NOT_REQUIRED)
            .setRequiresBatteryNotLow(true)
            .build()
        
        val taskReminderRequest = PeriodicWorkRequestBuilder<TaskNotificationWorker>(
            1, TimeUnit.DAYS
        )
            .setConstraints(constraints)
            .setInputData(
                Data.Builder()
                    .putString("userId", userId)
                    .build()
            )
            .setInitialDelay(calculateInitialDelay(), TimeUnit.MILLISECONDS)
            .build()
        
        workManager.enqueueUniquePeriodicWork(
            "daily_task_reminders_$userId",
            ExistingPeriodicWorkPolicy.REPLACE,
            taskReminderRequest
        )
    }
    
    fun cancelTaskReminders(userId: String) {
        workManager.cancelUniqueWork("daily_task_reminders_$userId")
    }
    
    private fun calculateInitialDelay(): Long {
        val calendar = java.util.Calendar.getInstance()
        val now = calendar.timeInMillis
        
        // Set to 9:00 AM
        calendar.set(java.util.Calendar.HOUR_OF_DAY, 9)
        calendar.set(java.util.Calendar.MINUTE, 0)
        calendar.set(java.util.Calendar.SECOND, 0)
        calendar.set(java.util.Calendar.MILLISECOND, 0)
        
        var scheduledTime = calendar.timeInMillis
        
        // If it's already past 9:00 AM today, schedule for tomorrow
        if (scheduledTime <= now) {
            scheduledTime += 24 * 60 * 60 * 1000 // Add 24 hours
        }
        
        return scheduledTime - now
    }
}


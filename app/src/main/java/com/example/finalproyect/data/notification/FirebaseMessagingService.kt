package com.example.finalproyect.data.notification

import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class FirebaseMessagingService : FirebaseMessagingService() {
    
    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        super.onMessageReceived(remoteMessage)
        
        // Handle FCM messages here
        val notificationHelper = NotificationHelper(this)
        
        remoteMessage.notification?.let { notification ->
            notificationHelper.showTaskReminderNotification(
                taskCount = 1,
                firstTaskTitle = notification.title ?: "Plant Care Reminder"
            )
        }
    }
    
    override fun onNewToken(token: String) {
        super.onNewToken(token)
        
        // Send token to server if needed
        // TODO: Implement token refresh logic
    }
}


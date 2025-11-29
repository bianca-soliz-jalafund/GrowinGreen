package com.example.finalproyect.di

import com.example.finalproyect.data.worker.TaskNotificationWorker
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object WorkerModule {
    // This module is needed for AssistedInject with Hilt
}


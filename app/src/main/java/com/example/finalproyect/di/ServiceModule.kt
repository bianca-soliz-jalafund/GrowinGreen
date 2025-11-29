package com.example.finalproyect.di

import com.example.finalproyect.data.notification.NotificationHelper
import com.example.finalproyect.data.security.PasswordHasher
import com.example.finalproyect.data.security.SecurityManager
import com.example.finalproyect.data.worker.TaskScheduler
import com.example.finalproyect.domain.service.TaskGenerationService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ServiceModule {
    @Provides
    @Singleton
    fun provideNotificationHelper(@ApplicationContext context: android.content.Context): NotificationHelper {
        return NotificationHelper(context)
    }

    @Provides
    @Singleton
    fun provideSecurityManager(@ApplicationContext context: android.content.Context): SecurityManager {
        return SecurityManager(context)
    }

    @Provides
    @Singleton
    fun provideTaskScheduler(@ApplicationContext context: android.content.Context): TaskScheduler {
        return TaskScheduler(context)
    }

    @Provides
    @Singleton
    fun provideTaskGenerationService(
        careGuideService: com.example.finalproyect.domain.service.PlantCareGuideService
    ): TaskGenerationService {
        return TaskGenerationService(careGuideService)
    }

    @Provides
    @Singleton
    fun providePlantCareGuideService(@ApplicationContext context: android.content.Context): com.example.finalproyect.domain.service.PlantCareGuideService {
        return com.example.finalproyect.domain.service.PlantCareGuideService(context)
    }
}
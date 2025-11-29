package com.example.finalproyect.di

import android.content.Context
import androidx.room.Room
import com.example.finalproyect.data.local.database.AppDatabase
import com.example.finalproyect.data.local.dao.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    
    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context.applicationContext,
            AppDatabase::class.java,
            "plant_care_database"
        )
        .fallbackToDestructiveMigration()
        .build()
    }
    
    @Provides
    fun provideUserDao(database: AppDatabase): UserDao = database.userDao()
    
    @Provides
    fun providePlantDao(database: AppDatabase): PlantDao = database.plantDao()
    
    @Provides
    fun providePlaceDao(database: AppDatabase): PlaceDao = database.placeDao()
    
    @Provides
    fun provideTaskDao(database: AppDatabase): TaskDao = database.taskDao()
    
    @Provides
    fun providePostDao(database: AppDatabase): PostDao = database.postDao()
}


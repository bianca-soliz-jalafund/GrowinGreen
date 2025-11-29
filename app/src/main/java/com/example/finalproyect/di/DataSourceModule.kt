package com.example.finalproyect.di

import com.example.finalproyect.data.local.datasource.AuthLocalDataSource
import com.example.finalproyect.data.local.datasource.PlantLocalDataSource
import com.example.finalproyect.data.local.datasource.PlaceLocalDataSource
import com.example.finalproyect.data.local.datasource.PostLocalDataSource
import com.example.finalproyect.data.local.datasource.TaskLocalDataSource
import com.example.finalproyect.data.remote.datasource.AuthRemoteDataSource
import com.example.finalproyect.data.remote.datasource.CommunityRemoteDataSource
import com.example.finalproyect.data.remote.datasource.PlantRemoteDataSource
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataSourceModule {

    @Provides
    @Singleton
    fun provideAuthLocalDataSource(
        userDao: com.example.finalproyect.data.local.dao.UserDao
    ): AuthLocalDataSource {
        return AuthLocalDataSource(userDao)
    }

    @Provides
    @Singleton
    fun providePlantLocalDataSource(
        plantDao: com.example.finalproyect.data.local.dao.PlantDao
    ): PlantLocalDataSource {
        return PlantLocalDataSource(plantDao)
    }

    @Provides
    @Singleton
    fun providePlaceLocalDataSource(
        placeDao: com.example.finalproyect.data.local.dao.PlaceDao
    ): PlaceLocalDataSource {
        return PlaceLocalDataSource(placeDao)
    }

    @Provides
    @Singleton
    fun provideTaskLocalDataSource(
        taskDao: com.example.finalproyect.data.local.dao.TaskDao
    ): TaskLocalDataSource {
        return TaskLocalDataSource(taskDao)
    }

    @Provides
    @Singleton
    fun providePostLocalDataSource(
        postDao: com.example.finalproyect.data.local.dao.PostDao
    ): PostLocalDataSource {
        return PostLocalDataSource(postDao)
    }

    @Provides
    @Singleton
    fun provideAuthRemoteDataSource(
        firebaseAuth: com.google.firebase.auth.FirebaseAuth,
        firestore: com.google.firebase.firestore.FirebaseFirestore
    ): AuthRemoteDataSource {
        return AuthRemoteDataSource(firebaseAuth, firestore)
    }

    @Provides
    @Singleton
    fun providePlantRemoteDataSource(
        perenualApiService: com.example.finalproyect.data.remote.api.PerenualApiService
    ): PlantRemoteDataSource {
        return PlantRemoteDataSource(perenualApiService)
    }

    @Provides
    @Singleton
    fun provideCommunityRemoteDataSource(
        firestore: com.google.firebase.firestore.FirebaseFirestore,
        storage: com.google.firebase.storage.FirebaseStorage
    ): CommunityRemoteDataSource {
        return CommunityRemoteDataSource(firestore, storage)
    }
}
package com.example.finalproyect.di

import com.example.finalproyect.data.repository.AuthRepositoryImpl
import com.example.finalproyect.data.repository.PlantRepositoryImpl
import com.example.finalproyect.data.repository.GardenRepositoryImpl
import com.example.finalproyect.data.repository.TaskRepositoryImpl
// Asegúrate de importar la implementación de CommunityRepository
import com.example.finalproyect.data.repository.CommunityRepositoryImpl
import com.example.finalproyect.domain.repository.AuthRepository
import com.example.finalproyect.domain.repository.PlantRepository
import com.example.finalproyect.domain.repository.GardenRepository
import com.example.finalproyect.domain.repository.TaskRepository
// Asegúrate de importar la interfaz de CommunityRepository
import com.example.finalproyect.domain.repository.CommunityRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindAuthRepository(
        authRepositoryImpl: AuthRepositoryImpl
    ): AuthRepository

    @Binds
    @Singleton
    abstract fun bindPlantRepository(
        plantRepositoryImpl: PlantRepositoryImpl
    ): PlantRepository

    @Binds
    @Singleton
    abstract fun bindGardenRepository(
        gardenRepositoryImpl: GardenRepositoryImpl
    ): GardenRepository

    @Binds
    @Singleton
    abstract fun bindTaskRepository(
        taskRepositoryImpl: TaskRepositoryImpl
    ): TaskRepository

    // ===== AÑADIR ESTA FUNCIÓN AQUÍ =====
    @Binds
    @Singleton
    abstract fun bindCommunityRepository(
        communityRepositoryImpl: CommunityRepositoryImpl
    ): CommunityRepository
}
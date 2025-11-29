package com.example.finalproyect.di

import com.example.finalproyect.domain.usecase.auth.*
import com.example.finalproyect.domain.usecase.community.*
import com.example.finalproyect.domain.usecase.garden.*
import com.example.finalproyect.domain.usecase.plant.*
import com.example.finalproyect.domain.usecase.task.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {
    
    // Auth Use Cases
    @Provides
    @Singleton
    fun provideSignUpUseCase(authRepository: com.example.finalproyect.domain.repository.AuthRepository): SignUpUseCase {
        return SignUpUseCase(authRepository)
    }
    
    @Provides
    @Singleton
    fun provideSignInUseCase(authRepository: com.example.finalproyect.domain.repository.AuthRepository): SignInUseCase {
        return SignInUseCase(authRepository)
    }
    
    @Provides
    @Singleton
    fun provideSignInWithGoogleUseCase(authRepository: com.example.finalproyect.domain.repository.AuthRepository): SignInWithGoogleUseCase {
        return SignInWithGoogleUseCase(authRepository)
    }
    
    @Provides
    @Singleton
    fun provideResetPasswordUseCase(authRepository: com.example.finalproyect.domain.repository.AuthRepository): ResetPasswordUseCase {
        return ResetPasswordUseCase(authRepository)
    }
    
    @Provides
    @Singleton
    fun provideSignOutUseCase(authRepository: com.example.finalproyect.domain.repository.AuthRepository): SignOutUseCase {
        return SignOutUseCase(authRepository)
    }
    
    @Provides
    @Singleton
    fun provideGetCurrentUserUseCase(authRepository: com.example.finalproyect.domain.repository.AuthRepository): GetCurrentUserUseCase {
        return GetCurrentUserUseCase(authRepository)
    }
    
    // Plant Use Cases
    @Provides
    @Singleton
    fun provideSearchPlantsUseCase(plantRepository: com.example.finalproyect.domain.repository.PlantRepository): SearchPlantsUseCase {
        return SearchPlantsUseCase(plantRepository)
    }
    
    @Provides
    @Singleton
    fun provideIdentifyPlantUseCase(plantRepository: com.example.finalproyect.domain.repository.PlantRepository): IdentifyPlantUseCase {
        return IdentifyPlantUseCase(plantRepository)
    }
    
    @Provides
    @Singleton
    fun provideAddPlantToGardenUseCase(plantRepository: com.example.finalproyect.domain.repository.PlantRepository): AddPlantToGardenUseCase {
        return AddPlantToGardenUseCase(plantRepository)
    }
    
    @Provides
    @Singleton
    fun provideGetUserPlantsUseCase(plantRepository: com.example.finalproyect.domain.repository.PlantRepository): GetUserPlantsUseCase {
        return GetUserPlantsUseCase(plantRepository)
    }
    
    // Garden Use Cases
    @Provides
    @Singleton
    fun provideGetUserGardenUseCase(gardenRepository: com.example.finalproyect.domain.repository.GardenRepository): GetUserGardenUseCase {
        return GetUserGardenUseCase(gardenRepository)
    }
    
    @Provides
    @Singleton
    fun provideCreatePlaceUseCase(gardenRepository: com.example.finalproyect.domain.repository.GardenRepository): CreatePlaceUseCase {
        return CreatePlaceUseCase(gardenRepository)
    }
    
    @Provides
    @Singleton
    fun provideGetUserPlacesUseCase(gardenRepository: com.example.finalproyect.domain.repository.GardenRepository): GetUserPlacesUseCase {
        return GetUserPlacesUseCase(gardenRepository)
    }
    
    @Provides
    @Singleton
    fun provideUpdatePlantUseCase(gardenRepository: com.example.finalproyect.domain.repository.GardenRepository): UpdatePlantUseCase {
        return UpdatePlantUseCase(gardenRepository)
    }
    
    @Provides
    @Singleton
    fun provideDeletePlantUseCase(gardenRepository: com.example.finalproyect.domain.repository.GardenRepository): DeletePlantUseCase {
        return DeletePlantUseCase(gardenRepository)
    }
    
    // Task Use Cases
    @Provides
    @Singleton
    fun provideGetTasksForDateUseCase(taskRepository: com.example.finalproyect.domain.repository.TaskRepository): GetTasksForDateUseCase {
        return GetTasksForDateUseCase(taskRepository)
    }
    
    @Provides
    @Singleton
    fun provideGetPendingTasksUseCase(taskRepository: com.example.finalproyect.domain.repository.TaskRepository): GetPendingTasksUseCase {
        return GetPendingTasksUseCase(taskRepository)
    }
    
    @Provides
    @Singleton
    fun provideMarkTaskCompletedUseCase(taskRepository: com.example.finalproyect.domain.repository.TaskRepository): MarkTaskCompletedUseCase {
        return MarkTaskCompletedUseCase(taskRepository)
    }

    @Provides
    @Singleton
    fun provideGenerateTasksForPlantUseCase(
        taskGenerationService: com.example.finalproyect.domain.service.TaskGenerationService,
        taskRepository: com.example.finalproyect.domain.repository.TaskRepository
    ): GenerateTasksForPlantUseCase {
        return GenerateTasksForPlantUseCase(taskGenerationService, taskRepository)
    }
    
    // Community Use Cases
    @Provides
    @Singleton
    fun provideCreatePostUseCase(communityRepository: com.example.finalproyect.domain.repository.CommunityRepository): CreatePostUseCase {
        return CreatePostUseCase(communityRepository)
    }
    
    @Provides
    @Singleton
    fun provideGetAllPostsUseCase(communityRepository: com.example.finalproyect.domain.repository.CommunityRepository): GetAllPostsUseCase {
        return GetAllPostsUseCase(communityRepository)
    }
    
    @Provides
    @Singleton
    fun provideLikePostUseCase(communityRepository: com.example.finalproyect.domain.repository.CommunityRepository): LikePostUseCase {
        return LikePostUseCase(communityRepository)
    }
    
    @Provides
    @Singleton
    fun provideUnlikePostUseCase(communityRepository: com.example.finalproyect.domain.repository.CommunityRepository): UnlikePostUseCase {
        return UnlikePostUseCase(communityRepository)
    }
    
    @Provides
    @Singleton
    fun provideUploadPostImageUseCase(communityRepository: com.example.finalproyect.domain.repository.CommunityRepository): UploadPostImageUseCase {
        return UploadPostImageUseCase(communityRepository)
    }
    
    @Provides
    @Singleton
    fun provideGetLeaderboardUseCase(communityRepository: com.example.finalproyect.domain.repository.CommunityRepository): GetLeaderboardUseCase {
        return GetLeaderboardUseCase(communityRepository)
    }
}


package com.example.finalproyect.data.repository

import com.example.finalproyect.data.local.datasource.PlantLocalDataSource
import com.example.finalproyect.data.local.datasource.PlaceLocalDataSource
import com.example.finalproyect.domain.entities.Plant
import com.example.finalproyect.domain.entities.Place
import com.example.finalproyect.domain.repository.GardenRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GardenRepositoryImpl @Inject constructor(
    private val plantLocalDataSource: PlantLocalDataSource,
    private val placeLocalDataSource: PlaceLocalDataSource
) : GardenRepository {
    
    override suspend fun addPlantToGarden(plant: Plant): Result<Unit> {
        return try {
            plantLocalDataSource.insertPlant(plant)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override fun getUserPlants(userId: String): Flow<List<Plant>> {
        return plantLocalDataSource.getUserPlants(userId)
    }
    
    override suspend fun getPlantById(plantId: String): Plant? {
        return plantLocalDataSource.getPlantById(plantId)
    }
    
    override suspend fun updatePlant(plant: Plant): Result<Unit> {
        return try {
            plantLocalDataSource.updatePlant(plant)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun deletePlant(plant: Plant): Result<Unit> {
        return try {
            plantLocalDataSource.deletePlant(plant)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override fun searchUserPlants(userId: String, query: String): Flow<List<Plant>> {
        return plantLocalDataSource.searchPlants(userId, query)
    }
    
    override suspend fun createPlace(place: Place): Result<Unit> {
        return try {
            placeLocalDataSource.insertPlace(place)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override fun getUserPlaces(userId: String): Flow<List<Place>> {
        return placeLocalDataSource.getUserPlaces(userId)
    }
    
    override suspend fun getPlaceById(placeId: String): Place? {
        return placeLocalDataSource.getPlaceById(placeId)
    }
    
    override suspend fun updatePlace(place: Place): Result<Unit> {
        return try {
            placeLocalDataSource.updatePlace(place)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun deletePlace(place: Place): Result<Unit> {
        return try {
            placeLocalDataSource.deletePlace(place)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}


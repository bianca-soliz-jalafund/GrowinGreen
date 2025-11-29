package com.example.finalproyect.data.repository

import android.net.Uri
import com.example.finalproyect.data.local.datasource.PlantLocalDataSource
import com.example.finalproyect.data.remote.datasource.PlantIdentificationDataSource
import com.example.finalproyect.data.remote.datasource.PlantRemoteDataSource
import com.example.finalproyect.data.remote.dto.PlantNetResultDto
import com.example.finalproyect.domain.entities.Plant
import com.example.finalproyect.domain.repository.PlantRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PlantRepositoryImpl @Inject constructor(
    private val remoteDataSource: PlantRemoteDataSource,
    private val identificationDataSource: PlantIdentificationDataSource, // <<< NUEVO
    private val localDataSource: PlantLocalDataSource
) : PlantRepository {

    override suspend fun searchPlants(query: String, page: Int): Result<List<Plant>> {
        return remoteDataSource.searchPlants(query)
    }

    override suspend fun identifyPlantFromUri(imageUri: Uri): Result<List<PlantNetResultDto>> {
        return identificationDataSource.identifyPlantFromUri(imageUri)
    }

    // Mantenemos estas funciones pero las marcamos como no implementadas por ahora
    override suspend fun getPlantsByPage(page: Int): Result<List<Plant>> = TODO()
    override suspend fun getPlantsByFamily(family: String, page: Int): Result<List<Plant>> = TODO()

    override suspend fun addPlantToGarden(plant: Plant): Result<Plant> {
        return try {
            localDataSource.insertPlant(plant)
            Result.success(plant)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override fun getUserPlants(userId: String): Flow<List<Plant>> {
        return localDataSource.getUserPlants(userId)
    }
    
    override suspend fun getPlantById(plantId: String): Plant? {
        return localDataSource.getPlantById(plantId)
    }
    
    override suspend fun updatePlant(plant: Plant): Result<Unit> {
        return try {
            localDataSource.updatePlant(plant)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun deletePlant(plant: Plant): Result<Unit> {
        return try {
            localDataSource.deletePlant(plant)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override fun searchUserPlants(userId: String, query: String): Flow<List<Plant>> {
        return localDataSource.searchPlants(userId, query)
    }
}


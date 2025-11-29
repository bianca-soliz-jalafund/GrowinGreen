package com.example.finalproyect.domain.repository

import android.net.Uri
import com.example.finalproyect.data.remote.dto.PlantNetResultDto
import com.example.finalproyect.domain.entities.Plant
import kotlinx.coroutines.flow.Flow

interface PlantRepository {
    suspend fun searchPlants(query: String, page: Int = 1): Result<List<Plant>>
    suspend fun getPlantsByPage(page: Int = 1): Result<List<Plant>>
    suspend fun getPlantsByFamily(family: String, page: Int = 1): Result<List<Plant>>
    suspend fun identifyPlantFromUri(imageUri: Uri): Result<List<PlantNetResultDto>>
    suspend fun addPlantToGarden(plant: Plant): Result<Plant>
    fun getUserPlants(userId: String): Flow<List<Plant>>
    suspend fun getPlantById(plantId: String): Plant?
    suspend fun updatePlant(plant: Plant): Result<Unit>
    suspend fun deletePlant(plant: Plant): Result<Unit>
    fun searchUserPlants(userId: String, query: String): Flow<List<Plant>>
}
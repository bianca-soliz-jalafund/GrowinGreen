package com.example.finalproyect.domain.repository

import com.example.finalproyect.domain.entities.Plant
import com.example.finalproyect.domain.entities.Place
import kotlinx.coroutines.flow.Flow

interface GardenRepository {
    suspend fun addPlantToGarden(plant: Plant): Result<Unit>
    fun getUserPlants(userId: String): Flow<List<Plant>>
    suspend fun getPlantById(plantId: String): Plant?
    suspend fun updatePlant(plant: Plant): Result<Unit>
    suspend fun deletePlant(plant: Plant): Result<Unit>
    fun searchUserPlants(userId: String, query: String): Flow<List<Plant>>
    
    suspend fun createPlace(place: Place): Result<Unit>
    fun getUserPlaces(userId: String): Flow<List<Place>>
    suspend fun getPlaceById(placeId: String): Place?
    suspend fun updatePlace(place: Place): Result<Unit>
    suspend fun deletePlace(place: Place): Result<Unit>
}


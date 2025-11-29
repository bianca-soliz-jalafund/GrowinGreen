package com.example.finalproyect.data.local.datasource

import com.example.finalproyect.data.local.dao.PlantDao
import com.example.finalproyect.data.local.entities.PlantEntity
import com.example.finalproyect.data.mappers.toDomain
import com.example.finalproyect.data.mappers.toEntity
import com.example.finalproyect.domain.entities.Plant
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PlantLocalDataSource @Inject constructor(
    private val plantDao: PlantDao
) {
    
    suspend fun insertPlant(plant: Plant) {
        plantDao.insertPlant(plant.toEntity())
    }
    
    fun getUserPlants(userId: String): Flow<List<Plant>> {
        return plantDao.getUserPlants(userId).map { entities ->
            entities.map { it.toDomain() }
        }
    }
    
    suspend fun getPlantById(plantId: String): Plant? {
        return plantDao.getPlantById(plantId)?.toDomain()
    }
    
    fun getPlantByIdFlow(plantId: String): Flow<Plant?> {
        return plantDao.getPlantByIdFlow(plantId).map { it?.toDomain() }
    }
    
    suspend fun updatePlant(plant: Plant) {
        plantDao.updatePlant(plant.toEntity())
    }
    
    suspend fun deletePlant(plant: Plant) {
        plantDao.deletePlant(plant.toEntity())
    }
    
    fun searchPlants(userId: String, query: String): Flow<List<Plant>> {
        return plantDao.searchPlants(userId, query).map { entities ->
            entities.map { it.toDomain() }
        }
    }
}


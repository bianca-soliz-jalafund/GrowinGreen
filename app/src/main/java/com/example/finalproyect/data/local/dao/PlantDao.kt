package com.example.finalproyect.data.local.dao

import androidx.room.*
import com.example.finalproyect.data.local.entities.PlantEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PlantDao {
    
    @Query("SELECT * FROM plants WHERE userId = :userId")
    fun getUserPlants(userId: String): Flow<List<PlantEntity>>
    
    @Query("SELECT * FROM plants WHERE id = :plantId")
    suspend fun getPlantById(plantId: String): PlantEntity?
    
    @Query("SELECT * FROM plants WHERE id = :plantId")
    fun getPlantByIdFlow(plantId: String): Flow<PlantEntity?>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPlant(plant: PlantEntity)
    
    @Update
    suspend fun updatePlant(plant: PlantEntity)
    
    @Delete
    suspend fun deletePlant(plant: PlantEntity)
    
    @Query("SELECT * FROM plants WHERE userId = :userId AND (commonName LIKE '%' || :query || '%' OR scientificName LIKE '%' || :query || '%' OR customName LIKE '%' || :query || '%')")
    fun searchPlants(userId: String, query: String): Flow<List<PlantEntity>>
}


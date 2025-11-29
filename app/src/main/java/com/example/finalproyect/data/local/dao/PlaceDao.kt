package com.example.finalproyect.data.local.dao

import androidx.room.*
import com.example.finalproyect.data.local.entities.PlaceEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PlaceDao {
    
    @Query("SELECT * FROM places WHERE userId = :userId")
    fun getUserPlaces(userId: String): Flow<List<PlaceEntity>>
    
    @Query("SELECT * FROM places WHERE id = :placeId")
    suspend fun getPlaceById(placeId: String): PlaceEntity?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPlace(place: PlaceEntity)
    
    @Update
    suspend fun updatePlace(place: PlaceEntity)
    
    @Delete
    suspend fun deletePlace(place: PlaceEntity)
}


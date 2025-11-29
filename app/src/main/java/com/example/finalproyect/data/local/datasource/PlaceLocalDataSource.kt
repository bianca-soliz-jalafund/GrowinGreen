package com.example.finalproyect.data.local.datasource

import com.example.finalproyect.data.local.dao.PlaceDao
import com.example.finalproyect.data.local.entities.PlaceEntity
import com.example.finalproyect.data.mappers.toDomain
import com.example.finalproyect.data.mappers.toEntity
import com.example.finalproyect.domain.entities.Place
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PlaceLocalDataSource @Inject constructor(
    private val placeDao: PlaceDao
) {
    
    suspend fun insertPlace(place: Place) {
        placeDao.insertPlace(place.toEntity())
    }
    
    fun getUserPlaces(userId: String): Flow<List<Place>> {
        return placeDao.getUserPlaces(userId).map { entities ->
            entities.map { it.toDomain() }
        }
    }
    
    suspend fun getPlaceById(placeId: String): Place? {
        return placeDao.getPlaceById(placeId)?.toDomain()
    }
    
    suspend fun updatePlace(place: Place) {
        placeDao.updatePlace(place.toEntity())
    }
    
    suspend fun deletePlace(place: Place) {
        placeDao.deletePlace(place.toEntity())
    }
}


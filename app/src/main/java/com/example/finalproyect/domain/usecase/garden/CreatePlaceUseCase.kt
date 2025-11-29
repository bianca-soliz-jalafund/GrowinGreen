package com.example.finalproyect.domain.usecase.garden

import com.example.finalproyect.domain.entities.Place
import com.example.finalproyect.domain.repository.GardenRepository
import java.util.UUID
import javax.inject.Inject

class CreatePlaceUseCase @Inject constructor(
    private val gardenRepository: GardenRepository
) {
    suspend operator fun invoke(
        name: String,
        latitude: Double,
        longitude: Double,
        description: String?,
        userId: String
    ): Result<Unit> {
        val place = Place(
            id = UUID.randomUUID().toString(),
            userId = userId,
            name = name,
            latitude = latitude,
            longitude = longitude,
            description = description
        )
        return gardenRepository.createPlace(place)
    }
}


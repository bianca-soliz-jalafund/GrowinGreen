package com.example.finalproyect.domain.usecase.garden

import com.example.finalproyect.domain.entities.Place
import com.example.finalproyect.domain.repository.GardenRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetUserPlacesUseCase @Inject constructor(
    private val gardenRepository: GardenRepository
) {
    operator fun invoke(userId: String): Flow<List<Place>> {
        return gardenRepository.getUserPlaces(userId)
    }
}


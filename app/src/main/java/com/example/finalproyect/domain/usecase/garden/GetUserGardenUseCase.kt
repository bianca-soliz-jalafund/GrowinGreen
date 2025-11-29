package com.example.finalproyect.domain.usecase.garden

import com.example.finalproyect.domain.entities.Plant
import com.example.finalproyect.domain.repository.GardenRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetUserGardenUseCase @Inject constructor(
    private val gardenRepository: GardenRepository
) {
    operator fun invoke(userId: String): Flow<List<Plant>> {
        return gardenRepository.getUserPlants(userId)
    }
}


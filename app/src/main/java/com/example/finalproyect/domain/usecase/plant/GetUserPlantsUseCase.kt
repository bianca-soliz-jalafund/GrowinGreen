package com.example.finalproyect.domain.usecase.plant

import com.example.finalproyect.domain.entities.Plant
import com.example.finalproyect.domain.repository.PlantRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetUserPlantsUseCase @Inject constructor(
    private val plantRepository: PlantRepository
) {
    operator fun invoke(userId: String): Flow<List<Plant>> {
        return plantRepository.getUserPlants(userId)
    }
}


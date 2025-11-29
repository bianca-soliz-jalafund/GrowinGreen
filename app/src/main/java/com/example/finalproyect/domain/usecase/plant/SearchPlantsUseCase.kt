package com.example.finalproyect.domain.usecase.plant

import com.example.finalproyect.domain.entities.Plant
import com.example.finalproyect.domain.repository.PlantRepository
import javax.inject.Inject

class SearchPlantsUseCase @Inject constructor(
    private val plantRepository: PlantRepository
) {
    suspend operator fun invoke(query: String, page: Int = 1): Result<List<Plant>> {
        return plantRepository.searchPlants(query, page)
    }
}


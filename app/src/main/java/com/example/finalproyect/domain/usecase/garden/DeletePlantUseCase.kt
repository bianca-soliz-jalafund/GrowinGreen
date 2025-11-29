package com.example.finalproyect.domain.usecase.garden

import com.example.finalproyect.domain.entities.Plant
import com.example.finalproyect.domain.repository.GardenRepository
import javax.inject.Inject

class DeletePlantUseCase @Inject constructor(
    private val gardenRepository: GardenRepository
) {
    suspend operator fun invoke(plant: Plant): Result<Unit> {
        return gardenRepository.deletePlant(plant)
    }
}


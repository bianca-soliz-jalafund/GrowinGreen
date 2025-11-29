package com.example.finalproyect.domain.usecase.plant

import com.example.finalproyect.domain.entities.Plant
import com.example.finalproyect.domain.repository.PlantRepository
import java.util.UUID
import javax.inject.Inject

// ... imports ...

class AddPlantToGardenUseCase @Inject constructor(
    private val plantRepository: PlantRepository
) {
    suspend operator fun invoke(plant: Plant, userId: String, customName: String): Result<Plant> {
        val plantWithUser = plant.copy(
            id = UUID.randomUUID().toString(),
            userId = userId,
            customName = customName
        )
        return plantRepository.addPlantToGarden(plantWithUser).map { plantWithUser }
    }
}

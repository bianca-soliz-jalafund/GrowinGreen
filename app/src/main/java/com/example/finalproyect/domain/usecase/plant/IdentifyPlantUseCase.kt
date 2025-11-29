package com.example.finalproyect.domain.usecase.plant

import android.net.Uri
import com.example.finalproyect.data.remote.dto.PlantNetResultDto
import com.example.finalproyect.domain.repository.PlantRepository
import javax.inject.Inject

class IdentifyPlantUseCase @Inject constructor(
    private val plantRepository: PlantRepository
) {
    suspend operator fun invoke(imageUri: Uri): Result<List<PlantNetResultDto>> {
        return plantRepository.identifyPlantFromUri(imageUri)
    }
}
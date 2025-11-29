// finalproyect/data/remote/datasource/PlantRemoteDataSource.kt

package com.example.finalproyect.data.remote.datasource

import com.example.finalproyect.data.remote.api.PerenualApiService
import com.example.finalproyect.data.remote.dto.PerenualPlantShortDto
import com.example.finalproyect.domain.entities.Plant
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PlantRemoteDataSource @Inject constructor(
    private val perenualApiService: PerenualApiService
) {
    // IMPORTANTE: Reemplaza con tu propia API Key de Perenual.com
    private val apiKey = "sk-mh5J68e015eb17ba110555" // TODO: Mover a BuildConfig

    suspend fun searchPlants(query: String): Result<List<Plant>> {
        return try {
            val response = perenualApiService.searchPlants(apiKey, query)
            val plants = response.data.map { it.toDomain() }
            Result.success(plants)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

// Función de mapeo de DTO a Entidad de Dominio
private fun PerenualPlantShortDto.toDomain(): Plant {
    return Plant(
        id = this.id.toString(),
        userId = "", // Se asignará al añadir al jardín
        commonName = this.commonName,
        scientificName = this.scientificName.firstOrNull() ?: "N/A",
        imageUrl = this.defaultImage?.originalUrl,
        family = null, // Perenual no provee esto en la búsqueda simple
        genus = null, // Perenual no provee esto en la búsqueda simple
        description = "Información detallada no disponible en la búsqueda.",
        careInstructions = "Cuidados generales por defecto."
    )
}
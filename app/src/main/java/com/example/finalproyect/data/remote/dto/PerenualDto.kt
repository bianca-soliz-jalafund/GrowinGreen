package com.example.finalproyect.data.remote.dto

import com.google.gson.annotations.SerializedName

// Para la lista de plantas
data class PerenualPlantListResponse(
    val data: List<PerenualPlantShortDto>
)

data class PerenualPlantShortDto(
    val id: Int,
    @SerializedName("common_name") val commonName: String,
    @SerializedName("scientific_name") val scientificName: List<String>,
    @SerializedName("default_image") val defaultImage: PerenualImageDto?
)

data class PerenualImageDto(
    @SerializedName("original_url") val originalUrl: String
)

// Para la identificación de plantas (PlantNet)
data class PlantNetResponse(
    val results: List<PlantNetResultDto>
)

data class PlantNetResultDto(
    val score: Double,
    @SerializedName("species") val species: PlantNetSpeciesDto
)

data class PlantNetSpeciesDto(
    @SerializedName("scientificNameWithoutAuthor") val scientificName: String,
    @SerializedName("commonNames") val commonNames: List<String>
)
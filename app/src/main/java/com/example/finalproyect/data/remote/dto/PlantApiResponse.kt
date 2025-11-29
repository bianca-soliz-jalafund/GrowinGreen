package com.example.finalproyect.data.remote.dto

import com.google.gson.annotations.SerializedName

data class PlantApiResponse(
    @SerializedName("data")
    val data: List<PlantDto>,
    @SerializedName("links")
    val links: LinksDto,
    @SerializedName("meta")
    val meta: MetaDto
)

data class PlantDto(
    @SerializedName("id")
    val id: Int,
    @SerializedName("common_name")
    val commonName: String?,
    @SerializedName("scientific_name")
    val scientificName: String,
    @SerializedName("image_url")
    val imageUrl: String?,
    @SerializedName("description")
    val description: String?,
    @SerializedName("family")
    val family: String?,
    @SerializedName("genus")
    val genus: String?,
    @SerializedName("species")
    val species: String?
)

data class LinksDto(
    @SerializedName("self")
    val self: String,
    @SerializedName("first")
    val first: String,
    @SerializedName("last")
    val last: String,
    @SerializedName("next")
    val next: String?
)

data class MetaDto(
    @SerializedName("total")
    val total: Int
)


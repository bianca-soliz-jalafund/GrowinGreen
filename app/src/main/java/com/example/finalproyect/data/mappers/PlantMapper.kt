package com.example.finalproyect.data.mappers

import com.example.finalproyect.data.local.entities.PlantEntity
import com.example.finalproyect.domain.entities.Plant

fun PlantEntity.toDomain(): Plant {
    return Plant(
        id = id,
        userId = userId,
        commonName = commonName,
        scientificName = scientificName,
        imageUrl = imageUrl,
        family = family,
        genus = genus,
        description = description,
        careInstructions = careInstructions,
        wateringFrequency = wateringFrequency,
        fertilizingFrequency = fertilizingFrequency,
        pruningFrequency = pruningFrequency,
        customName = customName,
        customNotes = customNotes,
        addedAt = addedAt,
        lastSyncAt = lastSyncAt
    )
}

fun Plant.toEntity(): PlantEntity {
    return PlantEntity(
        id = id,
        userId = userId,
        commonName = commonName,
        scientificName = scientificName,
        imageUrl = imageUrl,
        family = family,
        genus = genus,
        description = description,
        careInstructions = careInstructions,
        wateringFrequency = wateringFrequency,
        fertilizingFrequency = fertilizingFrequency,
        pruningFrequency = pruningFrequency,
        customName = customName,
        customNotes = customNotes,
        addedAt = addedAt,
        lastSyncAt = lastSyncAt
    )
}


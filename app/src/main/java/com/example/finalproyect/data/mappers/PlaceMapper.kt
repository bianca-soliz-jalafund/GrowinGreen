package com.example.finalproyect.data.mappers

import com.example.finalproyect.data.local.entities.PlaceEntity
import com.example.finalproyect.domain.entities.Place

fun PlaceEntity.toDomain(): Place {
    return Place(
        id = id,
        userId = userId,
        name = name,
        latitude = latitude,
        longitude = longitude,
        description = description,
        createdAt = createdAt,
        lastSyncAt = lastSyncAt
    )
}

fun Place.toEntity(): PlaceEntity {
    return PlaceEntity(
        id = id,
        userId = userId,
        name = name,
        latitude = latitude,
        longitude = longitude,
        description = description,
        createdAt = createdAt,
        lastSyncAt = lastSyncAt
    )
}


package com.example.finalproyect.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "places")
data class PlaceEntity(
    @PrimaryKey
    val id: String,
    val userId: String,
    val name: String,
    val latitude: Double,
    val longitude: Double,
    val description: String? = null,
    val createdAt: Date = Date(),
    val lastSyncAt: Date = Date()
)


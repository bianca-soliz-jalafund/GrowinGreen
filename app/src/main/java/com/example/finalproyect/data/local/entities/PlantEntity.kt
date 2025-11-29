package com.example.finalproyect.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "plants")
data class PlantEntity(
    @PrimaryKey
    val id: String,
    val userId: String,
    val commonName: String,
    val scientificName: String,
    val imageUrl: String? = null,
    val family: String? = null, // <<< AÑADIR
    val genus: String? = null,   // <<< AÑADIR
    val description: String? = null,
    val careInstructions: String? = null,
    val wateringFrequency: Int = 7, // days
    val fertilizingFrequency: Int = 30, // days
    val pruningFrequency: Int = 90, // days
    val customName: String? = null,
    val customNotes: String? = null,
    val addedAt: Date = Date(),
    val lastSyncAt: Date = Date()
)


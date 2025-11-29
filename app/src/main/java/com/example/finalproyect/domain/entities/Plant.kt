package com.example.finalproyect.domain.entities

import java.util.Date

data class Plant(
    val id: String,
    val userId: String,
    val commonName: String,
    val scientificName: String,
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
    val lastSyncAt: Date = Date(),
    val imageUrl: String?
)


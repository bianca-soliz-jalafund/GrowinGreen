package com.example.finalproyect.domain.entities

data class Place(
    val id: String = "", // <-- Valor por defecto
    val userId: String = "", // <-- Valor por defecto
    val name: String = "", // <-- Valor por defecto
    val latitude: Double = 0.0, // <-- Valor por defecto
    val longitude: Double = 0.0, // <-- Valor por defecto
    val description: String? = null,
    val createdAt: java.util.Date = java.util.Date(),
    val lastSyncAt: java.util.Date = java.util.Date()
)


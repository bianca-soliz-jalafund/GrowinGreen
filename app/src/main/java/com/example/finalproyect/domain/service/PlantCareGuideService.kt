// finalproyect/domain/service/PlantCareGuideService.kt

package com.example.finalproyect.domain.service

import android.content.Context
import android.util.Log
import com.example.finalproyect.domain.entities.Plant // Importa la entidad Plant
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import dagger.hilt.android.qualifiers.ApplicationContext
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

data class CareParameters(
    val wateringFrequency: Int = 7,
    val fertilizingFrequency: Int = 30,
    val pruningFrequency: Int = 90,
    val wateringPoints: Int = 10,
    val fertilizingPoints: Int = 15,
    val pruningPoints: Int = 12
)

@Singleton
class PlantCareGuideService @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val careData: Map<String, CareParameters> by lazy {
        loadCareDataFromJson()
    }

    // AHORA RECIBE EL OBJETO PLANTA COMPLETO
    fun getCareParameters(plant: Plant): CareParameters {
        val scientificName = plant.scientificName.lowercase()
        val genus = plant.genus?.lowercase() // Trefle a veces provee el género
        val family = plant.family?.lowercase() // y la familia

        Log.d("PlantCareGuide", "Searching params for: name='$scientificName', genus='$genus', family='$family'")

        // Estrategia de búsqueda por prioridad
        return careData[scientificName]
            ?: careData["genus:$genus"]
            ?: careData["family:$family"]
            ?: careData["default"]!!.also {
                Log.d("PlantCareGuide", "No specific rule found. Using default.")
            }
    }

    private fun loadCareDataFromJson(): Map<String, CareParameters> {
        return try {
            val jsonString = context.assets.open("plant_care_data.json")
                .bufferedReader()
                .use { it.readText() }
            val type = object : TypeToken<Map<String, CareParameters>>() {}.type
            Gson().fromJson(jsonString, type)
        } catch (ioException: IOException) {
            ioException.printStackTrace()
            // Si el archivo no existe, devuelve solo el default para no crashear
            mapOf("default" to CareParameters())
        }
    }
}

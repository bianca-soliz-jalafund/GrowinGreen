package com.example.finalproyect.data.remote.datasource

import android.content.Context
import android.net.Uri
import com.example.finalproyect.data.remote.api.PlantNetApiService
import com.example.finalproyect.data.remote.dto.PlantNetResultDto
import dagger.hilt.android.qualifiers.ApplicationContext // <<< AÑADE ESTA IMPORTACIÓN
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.toRequestBody
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PlantIdentificationDataSource @Inject constructor(
    private val plantNetApiService: PlantNetApiService,
    @ApplicationContext private val context: Context // <<< AÑADE LA ANOTACIÓN AQUÍ
) {
    // IMPORTANTE: Reemplaza con tu propia API Key de my.plantnet.org
    private val apiKey = "2b10vVYJ89olVUU5WnjLU4aPu" // TODO: Mover a BuildConfig

    suspend fun identifyPlantFromUri(imageUri: Uri): Result<List<PlantNetResultDto>> {
        return try {
            val inputStream = context.contentResolver.openInputStream(imageUri)
            val imageBytes = inputStream?.readBytes()
            inputStream?.close()

            if (imageBytes == null) {
                return Result.failure(Exception("Could not read image file."))
            }

            val requestBody = imageBytes.toRequestBody("image/jpeg".toMediaTypeOrNull())
            val imagePart = MultipartBody.Part.createFormData("images", "plant.jpg", requestBody)

            val response = plantNetApiService.identifyPlant(apiKey, imagePart)
            Result.success(response.results)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
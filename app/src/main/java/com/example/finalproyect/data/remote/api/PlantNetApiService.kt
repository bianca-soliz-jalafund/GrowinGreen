package com.example.finalproyect.data.remote.api

import com.example.finalproyect.data.remote.dto.PlantNetResponse
import okhttp3.MultipartBody
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part
import retrofit2.http.Query

interface PlantNetApiService {
    @Multipart
    @POST("identify/all")
    suspend fun identifyPlant(
        @Query("api-key") apiKey: String,
        @Part images: MultipartBody.Part
    ): PlantNetResponse
}
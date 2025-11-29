package com.example.finalproyect.data.remote.api

import com.example.finalproyect.data.remote.dto.PerenualPlantListResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface PerenualApiService {
    @GET("species-list")
    suspend fun searchPlants(
        @Query("key") apiKey: String,
        @Query("q") query: String
    ): PerenualPlantListResponse
}
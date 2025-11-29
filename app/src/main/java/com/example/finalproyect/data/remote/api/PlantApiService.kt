package com.example.finalproyect.data.remote.api

import com.example.finalproyect.data.remote.dto.PlantApiResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface PlantApiService {
    
    @GET("plants")
    suspend fun searchPlants(
        @Query("q") query: String,
        @Query("page") page: Int = 1,
        @Query("token") token: String
    ): PlantApiResponse
    
    @GET("plants")
    suspend fun getPlantsByPage(
        @Query("page") page: Int = 1,
        @Query("token") token: String
    ): PlantApiResponse
    
    @GET("plants")
    suspend fun getPlantsByFamily(
        @Query("filter[family]") family: String,
        @Query("page") page: Int = 1,
        @Query("token") token: String
    ): PlantApiResponse
}


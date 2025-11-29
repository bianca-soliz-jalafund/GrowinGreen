package com.example.finalproyect.di

import com.example.finalproyect.data.remote.api.PerenualApiService
import com.example.finalproyect.data.remote.api.PlantApiService
import com.example.finalproyect.data.remote.api.PlantNetApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideHttpLoggingInterceptor(): HttpLoggingInterceptor {
        return HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
    }

    @Provides
    @Singleton
    fun provideOkHttpClient(loggingInterceptor: HttpLoggingInterceptor): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .build()
    }

    // --- Instancia de Retrofit para Trefle API ---
    @Provides
    @Singleton
    @TrefleRetrofit // Etiqueta
    fun provideTrefleRetrofit(okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://trefle.io/api/v1/")
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun providePlantApiService(@TrefleRetrofit retrofit: Retrofit): PlantApiService { // Pide la etiqueta correcta
        return retrofit.create(PlantApiService::class.java)
    }

    // --- Instancia de Retrofit para Perenual API ---
    @Provides
    @Singleton
    @PerenualRetrofit // Etiqueta
    fun providePerenualRetrofit(okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://perenual.com/api/")
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun providePerenualApiService(@PerenualRetrofit retrofit: Retrofit): PerenualApiService { // Pide la etiqueta correcta
        return retrofit.create(PerenualApiService::class.java)
    }

    // --- Instancia de Retrofit para PlantNet API ---
    @Provides
    @Singleton
    @PlantNetRetrofit // Etiqueta
    fun providePlantNetRetrofit(okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://my-api.plantnet.org/v2/")
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun providePlantNetApiService(@PlantNetRetrofit retrofit: Retrofit): PlantNetApiService { // Pide la etiqueta correcta
        return retrofit.create(PlantNetApiService::class.java)
    }
}
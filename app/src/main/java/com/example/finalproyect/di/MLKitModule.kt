package com.example.finalproyect.di

import android.content.Context
import com.google.mlkit.vision.label.ImageLabeling
import com.google.mlkit.vision.label.defaults.ImageLabelerOptions
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object MLKitModule {

    @Provides
    @Singleton
    fun provideImageLabeler(): com.google.mlkit.vision.label.ImageLabeler {
        return ImageLabeling.getClient(ImageLabelerOptions.DEFAULT_OPTIONS)
    }
}


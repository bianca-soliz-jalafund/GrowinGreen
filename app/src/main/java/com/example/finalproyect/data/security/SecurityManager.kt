package com.example.finalproyect.data.security

import android.content.Context
import android.content.pm.PackageManager
import androidx.core.content.ContextCompat
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SecurityManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    
    fun hasPermission(permission: String): Boolean {
        return ContextCompat.checkSelfPermission(
            context,
            permission
        ) == PackageManager.PERMISSION_GRANTED
    }
    
    fun hasLocationPermission(): Boolean {
        return hasPermission(android.Manifest.permission.ACCESS_FINE_LOCATION) ||
                hasPermission(android.Manifest.permission.ACCESS_COARSE_LOCATION)
    }
    
    fun hasCameraPermission(): Boolean {
        return hasPermission(android.Manifest.permission.CAMERA)
    }
    
    fun hasStoragePermission(): Boolean {
        return hasPermission(android.Manifest.permission.READ_EXTERNAL_STORAGE) ||
                hasPermission(android.Manifest.permission.READ_MEDIA_IMAGES)
    }
    
    fun hasNotificationPermission(): Boolean {
        return hasPermission(android.Manifest.permission.POST_NOTIFICATIONS)
    }
    
    fun getRequiredPermissions(): List<String> {
        return listOf(
            android.Manifest.permission.ACCESS_FINE_LOCATION,
            android.Manifest.permission.CAMERA,
            android.Manifest.permission.READ_EXTERNAL_STORAGE,
            android.Manifest.permission.POST_NOTIFICATIONS
        )
    }
    
    fun getMissingPermissions(): List<String> {
        return getRequiredPermissions().filter { !hasPermission(it) }
    }
}


package com.example.finalproyect.data.security

import okhttp3.CertificatePinner
import okhttp3.OkHttpClient
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NetworkSecurity @Inject constructor() {
    
    fun createSecureOkHttpClient(): OkHttpClient {
        val certificatePinner = CertificatePinner.Builder()
            .add("api.trefle.io", "sha256/AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA=")
            .add("firebase.googleapis.com", "sha256/AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA=")
            .add("firestore.googleapis.com", "sha256/AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA=")
            .build()
        
        return OkHttpClient.Builder()
            .certificatePinner(certificatePinner)
            .build()
    }
    
    fun validateUrl(url: String): Boolean {
        return url.startsWith("https://") && 
               (url.contains("trefle.io") || 
                url.contains("firebase.googleapis.com") || 
                url.contains("firestore.googleapis.com") ||
                url.contains("storage.googleapis.com"))
    }
}


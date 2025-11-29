package com.example.finalproyect.data.security

import java.security.MessageDigest
import java.security.SecureRandom
import java.util.Base64
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PasswordHasher @Inject constructor() {
    
    private val secureRandom = SecureRandom()
    
    fun hashPassword(password: String): PasswordHash {
        val salt = generateSalt()
        val hashedPassword = hashWithSalt(password, salt)
        return PasswordHash(hashedPassword, salt)
    }
    
    fun verifyPassword(password: String, passwordHash: PasswordHash): Boolean {
        val hashedPassword = hashWithSalt(password, passwordHash.salt)
        return hashedPassword == passwordHash.hash
    }
    
    private fun generateSalt(): String {
        val salt = ByteArray(32)
        secureRandom.nextBytes(salt)
        return Base64.getEncoder().encodeToString(salt)
    }
    
    private fun hashWithSalt(password: String, salt: String): String {
        val messageDigest = MessageDigest.getInstance("SHA-256")
        val saltedPassword = password + salt
        val hashBytes = messageDigest.digest(saltedPassword.toByteArray())
        return Base64.getEncoder().encodeToString(hashBytes)
    }
}

data class PasswordHash(
    val hash: String,
    val salt: String
)


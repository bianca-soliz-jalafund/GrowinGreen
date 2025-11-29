package com.example.finalproyect.domain.repository

import com.example.finalproyect.domain.entities.User
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    suspend fun signUpWithEmail(email: String, password: String): Result<User>
    suspend fun signInWithEmail(email: String, password: String): Result<User>
    suspend fun signInWithGoogle(idToken: String): Result<User>
    suspend fun resetPassword(email: String): Result<Unit>
    suspend fun signOut(): Result<Unit>
    fun getCurrentUser(): User?
    suspend fun getCurrentUserData(): User?
    fun getCurrentUserFlow(): Flow<User?>
    suspend fun updateUserProfile(user: User): Result<User>
}


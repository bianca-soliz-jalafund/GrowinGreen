package com.example.finalproyect.data.repository

import com.example.finalproyect.data.local.datasource.AuthLocalDataSource
import com.example.finalproyect.data.remote.datasource.AuthRemoteDataSource
import com.example.finalproyect.domain.entities.User
import com.example.finalproyect.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepositoryImpl @Inject constructor(
    private val remoteDataSource: AuthRemoteDataSource,
    private val localDataSource: AuthLocalDataSource
) : AuthRepository {

    override suspend fun signUpWithEmail(email: String, password: String): Result<User> {
        return try {
            val result = remoteDataSource.signUpWithEmail(email, password)
            if (result.isSuccess) {
                val user = result.getOrNull()
                if (user != null) {
                    localDataSource.saveUser(user)
                    Result.success(user)
                } else {
                    Result.failure(Exception("User is null"))
                }
            } else {
                Result.failure(result.exceptionOrNull() ?: Exception("Unknown error"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun signInWithEmail(email: String, password: String): Result<User> {
        return try {
            val result = remoteDataSource.signInWithEmail(email, password)
            if (result.isSuccess) {
                val user = result.getOrNull()
                if (user != null) {
                    localDataSource.saveUser(user)
                    Result.success(user)
                } else {
                    Result.failure(Exception("User is null"))
                }
            } else {
                Result.failure(result.exceptionOrNull() ?: Exception("Unknown error"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun signInWithGoogle(idToken: String): Result<User> {
        return try {
            val result = remoteDataSource.signInWithGoogle(idToken)
            if (result.isSuccess) {
                val user = result.getOrNull()
                if (user != null) {
                    localDataSource.saveUser(user)
                    Result.success(user)
                } else {
                    Result.failure(Exception("User is null"))
                }
            } else {
                Result.failure(result.exceptionOrNull() ?: Exception("Unknown error"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun resetPassword(email: String): Result<Unit> {
        return try {
            remoteDataSource.resetPassword(email)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun signOut(): Result<Unit> {
        return try {
            remoteDataSource.signOut()
            val currentUser = getCurrentUser()
            currentUser?.let { localDataSource.deleteUser(it) }
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override fun getCurrentUser(): User? {
        val firebaseUser = remoteDataSource.getCurrentUser()
        return firebaseUser?.let {
            User(uid = it.uid, email = it.email ?: "", username = it.displayName ?: "")
        }
    }
    
    override suspend fun getCurrentUserData(): User? {
        return remoteDataSource.getCurrentUserData()?.also { user ->
            localDataSource.saveUser(user)
        }
    }
    
    override fun getCurrentUserFlow(): Flow<User?> {
        val currentUser = getCurrentUser()
        return currentUser?.let { user ->
            localDataSource.getUserByIdFlow(user.uid)
        } ?: kotlinx.coroutines.flow.flowOf(null)
    }
    
    override suspend fun updateUserProfile(user: User): Result<User> {
        return try {
            localDataSource.updateUser(user)
            // TODO: Update in Firebase as well
            Result.success(user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

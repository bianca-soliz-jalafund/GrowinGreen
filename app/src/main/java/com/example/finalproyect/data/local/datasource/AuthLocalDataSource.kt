package com.example.finalproyect.data.local.datasource

import com.example.finalproyect.data.local.dao.UserDao
import com.example.finalproyect.data.local.entities.UserEntity
import com.example.finalproyect.data.mappers.toDomain
import com.example.finalproyect.data.mappers.toEntity
import com.example.finalproyect.domain.entities.User
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthLocalDataSource @Inject constructor(
    private val userDao: UserDao
) {
    
    suspend fun saveUser(user: User) {
        userDao.insertUser(user.toEntity())
    }
    
    suspend fun getUserById(uid: String): User? {
        return userDao.getUserById(uid)?.toDomain()
    }
    
    fun getUserByIdFlow(uid: String): Flow<User?> {
        return userDao.getUserByIdFlow(uid).map { it?.toDomain() }
    }
    
    suspend fun updateUser(user: User) {
        userDao.updateUser(user.toEntity())
    }
    
    suspend fun updateUserPoints(uid: String, points: Int) {
        userDao.updateUserPoints(uid, points)
    }
    
    suspend fun deleteUser(user: User) {
        userDao.deleteUser(user.toEntity())
    }
}


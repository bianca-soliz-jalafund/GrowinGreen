package com.example.finalproyect.domain.repository

import com.example.finalproyect.domain.entities.Post
import com.example.finalproyect.domain.entities.User
import kotlinx.coroutines.flow.Flow

interface CommunityRepository {
    suspend fun createPost(post: Post): Result<Post>
    fun getAllPosts(): Flow<List<Post>>
    suspend fun refreshPosts(): Result<Unit>
    fun getUserPosts(userId: String): Flow<List<Post>>
    suspend fun likePost(postId: String, userId: String): Result<Unit>
    suspend fun unlikePost(postId: String, userId: String): Result<Unit>
    suspend fun uploadPostImage(imageUri: String): Result<String>
    suspend fun getLeaderboard(filterField: String): Result<List<User>>
    suspend fun incrementUserScore(userId: String, pointsField: String, amount: Long): Result<Unit>
    suspend fun updateUserPoints(userId: String, points: Int): Result<Unit>
}


package com.example.finalproyect.data.repository

import com.example.finalproyect.data.local.datasource.PostLocalDataSource
import com.example.finalproyect.data.remote.datasource.CommunityRemoteDataSource
import com.example.finalproyect.domain.entities.Post
import com.example.finalproyect.domain.entities.User
import com.example.finalproyect.domain.repository.CommunityRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CommunityRepositoryImpl @Inject constructor(
    private val remoteDataSource: CommunityRemoteDataSource,
    private val localDataSource: PostLocalDataSource
) : CommunityRepository {

    override suspend fun createPost(post: Post): Result<Post> {
        return try {
            val createdPost = remoteDataSource.createPost(post).getOrThrow()
            localDataSource.insertPost(createdPost)
            Result.success(createdPost)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override fun getAllPosts(): Flow<List<Post>> {
        return localDataSource.getAllPosts()
    }
    
    override suspend fun refreshPosts(): Result<Unit> {
        return try {
            val posts = remoteDataSource.getAllPosts().getOrThrow()
            posts.forEach { post ->
                localDataSource.insertPost(post)
            }
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override fun getUserPosts(userId: String): Flow<List<Post>> {
        return localDataSource.getUserPosts(userId)
    }

    override suspend fun likePost(postId: String, userId: String): Result<Unit> {
        return try {
            remoteDataSource.likePost(postId, userId)
            // Update local data
            val post = localDataSource.getPostById(postId)
            post?.let { currentPost ->
                val updatedPost = currentPost.copy(
                    likesCount = currentPost.likesCount + 1,
                    isLikedByCurrentUser = true
                )
                localDataSource.updatePost(updatedPost)
            }
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun unlikePost(postId: String, userId: String): Result<Unit> {
        return try {
            remoteDataSource.unlikePost(postId, userId)
            // Update local data
            val post = localDataSource.getPostById(postId)
            post?.let { currentPost ->
                val updatedPost = currentPost.copy(
                    likesCount = maxOf(0, currentPost.likesCount - 1),
                    isLikedByCurrentUser = false
                )
                localDataSource.updatePost(updatedPost)
            }
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun uploadPostImage(imageUri: String): Result<String> {
        return remoteDataSource.uploadPostImage(imageUri)
    }

    override suspend fun getLeaderboard(filterField: String): Result<List<User>> {
        return remoteDataSource.getLeaderboard(filterField)
    }

    override suspend fun incrementUserScore(userId: String, pointsField: String, amount: Long): Result<Unit> {
        return remoteDataSource.incrementUserScore(userId, pointsField, amount)
    }
    
    override suspend fun updateUserPoints(userId: String, points: Int): Result<Unit> {
        return remoteDataSource.updateUserPoints(userId, points)
    }
}

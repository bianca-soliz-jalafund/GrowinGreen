package com.example.finalproyect.data.local.datasource

import com.example.finalproyect.data.local.dao.PostDao
import com.example.finalproyect.data.local.entities.PostEntity
import com.example.finalproyect.data.mappers.toDomain
import com.example.finalproyect.data.mappers.toEntity
import com.example.finalproyect.domain.entities.Post
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PostLocalDataSource @Inject constructor(
    private val postDao: PostDao
) {
    
    suspend fun insertPost(post: Post) {
        postDao.insertPost(post.toEntity())
    }
    
    fun getAllPosts(): Flow<List<Post>> {
        return postDao.getAllPosts().map { entities ->
            entities.map { it.toDomain() }
        }
    }
    
    fun getUserPosts(userId: String): Flow<List<Post>> {
        return postDao.getUserPosts(userId).map { entities ->
            entities.map { it.toDomain() }
        }
    }
    
    suspend fun getPostById(postId: String): Post? {
        return postDao.getPostById(postId)?.toDomain()
    }
    
    suspend fun updatePost(post: Post) {
        postDao.updatePost(post.toEntity())
    }
    
    suspend fun deletePost(post: Post) {
        postDao.deletePost(post.toEntity())
    }
    
    suspend fun updatePostLikes(postId: String, likesCount: Int, isLiked: Boolean) {
        postDao.updatePostLikes(postId, likesCount, isLiked)
    }
}


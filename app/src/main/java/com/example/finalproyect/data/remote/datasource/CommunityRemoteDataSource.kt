package com.example.finalproyect.data.remote.datasource

import com.example.finalproyect.domain.entities.Post
import com.example.finalproyect.domain.entities.User
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage
import kotlinx.coroutines.tasks.await
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton
import com.google.firebase.firestore.FieldValue


@Singleton
class CommunityRemoteDataSource @Inject constructor(
    private val firestore: FirebaseFirestore,
    private val storage: FirebaseStorage
) {
    
    suspend fun createPost(post: Post): Result<Post> {
        return try {
            firestore.collection("posts")
                .document(post.id)
                .set(post)
                .await()
            Result.success(post)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun getAllPosts(): Result<List<Post>> {
        return try {
            val snapshot = firestore.collection("posts")
                .orderBy("createdAt", com.google.firebase.firestore.Query.Direction.DESCENDING)
                .get()
                .await()
            
            val posts = snapshot.documents.mapNotNull { document ->
                document.toObject(Post::class.java)
            }
            Result.success(posts)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun getUserPosts(userId: String): Result<List<Post>> {
        return try {
            val snapshot = firestore.collection("posts")
                .whereEqualTo("userId", userId)
                .orderBy("createdAt", com.google.firebase.firestore.Query.Direction.DESCENDING)
                .get()
                .await()
            
            val posts = snapshot.documents.mapNotNull { document ->
                document.toObject(Post::class.java)
            }
            Result.success(posts)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun likePost(postId: String, userId: String): Result<Unit> {
        return try {
            val postRef = firestore.collection("posts").document(postId)
            firestore.runTransaction { transaction ->
                val snapshot = transaction.get(postRef)
                val post = snapshot.toObject(Post::class.java)
                if (post != null) {
                    val newLikesCount = post.likesCount + 1
                    transaction.update(postRef, "likesCount", newLikesCount)
                }
            }.await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun unlikePost(postId: String, userId: String): Result<Unit> {
        return try {
            val postRef = firestore.collection("posts").document(postId)
            firestore.runTransaction { transaction ->
                val snapshot = transaction.get(postRef)
                val post = snapshot.toObject(Post::class.java)
                if (post != null && post.likesCount > 0) {
                    val newLikesCount = post.likesCount - 1
                    transaction.update(postRef, "likesCount", newLikesCount)
                }
            }.await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun uploadPostImage(imageUri: String): Result<String> {
        return try {
            val fileName = "post_images/${UUID.randomUUID()}.jpg"
            val ref = storage.reference.child(fileName)
            
            val uploadTask = ref.putFile(android.net.Uri.parse(imageUri)).await()
            val downloadUrl = ref.downloadUrl.await()
            
            Result.success(downloadUrl.toString())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getLeaderboard(filterField: String): Result<List<User>> {
        return try {
            val snapshot = firestore.collection("users")
                .orderBy(filterField, com.google.firebase.firestore.Query.Direction.DESCENDING) // <<< USA EL FILTRO
                .limit(50)
                .get()
                .await()
            
            val users = snapshot.documents.mapNotNull { document ->
                document.toObject(User::class.java)
            }
            Result.success(users)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun updateUserPoints(userId: String, points: Int): Result<Unit> {
        return try {
            firestore.collection("users")
                .document(userId)
                .update("totalPoints", points)
                .await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun incrementUserScore(userId: String, pointsField: String, amount: Long): Result<Unit> {
        return try {
            val userRef = firestore.collection("users").document(userId)
            firestore.runTransaction { transaction ->
                // Primero, incrementamos el score específico (watering, social, etc.)
                transaction.update(userRef, pointsField, FieldValue.increment(amount))
                // Luego, incrementamos el total de puntos
                transaction.update(userRef, "totalPoints", FieldValue.increment(amount))
            }.await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}


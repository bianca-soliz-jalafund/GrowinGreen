package com.example.finalproyect.domain.usecase.community

import com.example.finalproyect.domain.entities.Post
import com.example.finalproyect.domain.repository.CommunityRepository
import java.util.UUID
import javax.inject.Inject

class CreatePostUseCase @Inject constructor(
    private val communityRepository: CommunityRepository
) {
    suspend operator fun invoke(
        userId: String,
        username: String,
        userProfileImageUrl: String?,
        content: String,
        imageUrl: String?
    ): Result<Post> {
        val post = Post(
            id = UUID.randomUUID().toString(),
            userId = userId,
            username = username,
            userProfileImageUrl = userProfileImageUrl,
            content = content,
            imageUrl = imageUrl
        )
        return communityRepository.createPost(post)
    }
}


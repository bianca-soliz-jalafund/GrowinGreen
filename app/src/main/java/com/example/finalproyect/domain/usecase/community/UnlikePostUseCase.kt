package com.example.finalproyect.domain.usecase.community

import com.example.finalproyect.domain.repository.CommunityRepository
import javax.inject.Inject

class UnlikePostUseCase @Inject constructor(
    private val communityRepository: CommunityRepository
) {
    suspend operator fun invoke(postId: String, userId: String): Result<Unit> {
        return communityRepository.unlikePost(postId, userId)
    }
}


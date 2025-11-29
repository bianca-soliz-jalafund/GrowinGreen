package com.example.finalproyect.domain.usecase.community

import com.example.finalproyect.domain.entities.Post
import com.example.finalproyect.domain.repository.CommunityRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetAllPostsUseCase @Inject constructor(
    private val communityRepository: CommunityRepository
) {
    operator fun invoke(): Flow<List<Post>> {
        return communityRepository.getAllPosts()
    }
}


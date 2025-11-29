package com.example.finalproyect.domain.usecase.community

import com.example.finalproyect.domain.repository.CommunityRepository
import javax.inject.Inject

class UploadPostImageUseCase @Inject constructor(
    private val communityRepository: CommunityRepository
) {
    suspend operator fun invoke(imageUri: String): Result<String> {
        return communityRepository.uploadPostImage(imageUri)
    }
}


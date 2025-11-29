package com.example.finalproyect.domain.usecase.community

import com.example.finalproyect.domain.entities.User
import com.example.finalproyect.domain.repository.CommunityRepository
import javax.inject.Inject

class GetLeaderboardUseCase @Inject constructor(
    private val communityRepository: CommunityRepository
) {
    suspend operator fun invoke(filterField: String): Result<List<User>> {
        return communityRepository.getLeaderboard(filterField)
    }
}


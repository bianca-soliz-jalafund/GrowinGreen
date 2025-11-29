package com.example.finalproyect.domain.usecase.auth

import com.example.finalproyect.domain.entities.User
import com.example.finalproyect.domain.repository.AuthRepository
import javax.inject.Inject

class SignInWithGoogleUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(idToken: String): Result<User> {
        return authRepository.signInWithGoogle(idToken)
    }
}


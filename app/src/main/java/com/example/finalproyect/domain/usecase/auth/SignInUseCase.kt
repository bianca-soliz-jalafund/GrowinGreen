package com.example.finalproyect.domain.usecase.auth

import com.example.finalproyect.domain.entities.User
import com.example.finalproyect.domain.repository.AuthRepository
import javax.inject.Inject

class SignInUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(email: String, password: String): Result<User> {
        return authRepository.signInWithEmail(email, password)
    }
}


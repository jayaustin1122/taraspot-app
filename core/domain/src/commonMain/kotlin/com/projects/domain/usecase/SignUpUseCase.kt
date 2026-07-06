package com.projects.domain.usecase

import com.projects.common.network.Response
import com.projects.domain.model.AuthResult
import com.projects.domain.repository.AuthRepository

class SignUpUseCase(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(
        name: String,
        email: String,
        password: String
    ): Response<AuthResult> {
        return authRepository.signUp(name, email, password)
    }
}
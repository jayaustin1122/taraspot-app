package com.projects.domain.usecase

import com.projects.common.network.Response
import com.projects.domain.model.AuthResult
import com.projects.domain.repository.AuthRepository

class SignInUseCase(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(email: String, password: String): Response<AuthResult> {
        return authRepository.signIn(email, password)
    }
}

package com.projects.domain.usecase

import com.projects.common.network.Response
import com.projects.domain.model.AuthResult
import com.projects.domain.repository.AuthRepository

class SignInUseCaseImpl(
    private val authRepository: AuthRepository
) : SignInUseCase {
    override suspend fun invoke(email: String, password: String): Response<AuthResult> {
        return authRepository.signIn(email, password)
    }
}

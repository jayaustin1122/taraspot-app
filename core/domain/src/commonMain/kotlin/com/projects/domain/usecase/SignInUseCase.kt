package com.projects.domain.usecase

import com.projects.common.network.Response
import com.projects.domain.model.AuthResult

interface SignInUseCase {
    suspend operator fun invoke(email: String, password: String): Response<AuthResult>
}

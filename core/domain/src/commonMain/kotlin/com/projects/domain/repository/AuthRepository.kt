package com.projects.domain.repository

import com.projects.common.network.Response
import com.projects.domain.model.AuthResult

interface AuthRepository {
    suspend fun signIn(email: String, password: String): Response<AuthResult>
}

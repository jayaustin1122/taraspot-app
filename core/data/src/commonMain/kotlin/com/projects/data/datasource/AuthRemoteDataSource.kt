package com.projects.data.datasource

import com.projects.common.network.Response
import com.projects.domain.model.AuthResult

interface AuthRemoteDataSource {
    suspend fun signIn(email: String, password: String): Response<AuthResult>
}

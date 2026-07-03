package com.projects.data.repository

import com.projects.common.network.Response
import com.projects.data.datasource.AuthRemoteDataSource
import com.projects.domain.model.AuthResult
import com.projects.domain.repository.AuthRepository

class AuthRepositoryImpl(
    private val remoteDataSource: AuthRemoteDataSource
) : AuthRepository {
    override suspend fun signIn(email: String, password: String): Response<AuthResult> {
        return remoteDataSource.signIn(email, password)
    }
}

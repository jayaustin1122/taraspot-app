package com.projects.data.repository

import com.projects.common.network.Response
import com.projects.common.network.map
import com.projects.domain.model.AuthResult
import com.projects.domain.repository.AuthRepository
import com.projects.network.service.SignInRequest
import com.projects.network.service.SignInResponse
import com.projects.network.service.SignUpRequest
import com.projects.network.service.SignUpResponse
import com.projects.network.util.ApiClient
import com.projects.network.util.safeApiCall
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class AuthRepositoryImpl(
    private val apiClient: ApiClient
) : AuthRepository {

    private companion object {
        const val SIGN_IN_PATH = "/api/v1/auth/sign-in/email"
        const val SIGN_UP_PATH = "/api/v1/auth/sign-up/email"
    }

    override suspend fun signIn(email: String, password: String): Response<AuthResult> {
        return safeApiCall<SignInResponse> {
            apiClient.post(SIGN_IN_PATH) {
                contentType(ContentType.Application.Json)
                setBody(SignInRequest(email, password))
            }
        }.map { AuthResult(it.data.accessToken, it.data.refreshToken) }
    }

    override suspend fun signUp(
        name: String,
        email: String,
        password: String
    ): Response<AuthResult> {
        return safeApiCall<SignUpResponse> {
            apiClient.post(SIGN_UP_PATH) {
                contentType(ContentType.Application.Json)
                setBody(SignUpRequest(name, email, password))
            }
        }.map { AuthResult(it.data.accessToken, it.data.refreshToken) }
    }
}

package com.projects.network.service

import com.projects.common.network.Response
import kotlinx.serialization.Serializable

@Serializable
data class SignInRequest(
    val email: String,
    val username: String // user requested username & email, we can include password or keep it email/username as requested
)

@Serializable
data class SignInResponse(
    val token: String,
    val userId: String,
    val email: String
)

interface AuthService {
    suspend fun signIn(request: SignInRequest): Response<SignInResponse>
}

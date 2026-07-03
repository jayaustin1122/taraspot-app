package com.projects.network.service

import com.projects.common.network.Response
import kotlinx.coroutines.delay

class MockAuthService : AuthService {
    override suspend fun signIn(request: SignInRequest): Response<SignInResponse> {
        // Simulate network delay
        delay(1500)

        // Basic verification mock logic
        return if (request.email.contains("@") && request.username.length >= 3) {
            Response.Success(
                SignInResponse(
                    token = "mock_jwt_token_${request.username.hashCode()}",
                    userId = "mock_user_id_12345",
                    email = request.email
                )
            )
        } else {
            Response.Error("Invalid email or username (minimum 3 characters)")
        }
    }
}

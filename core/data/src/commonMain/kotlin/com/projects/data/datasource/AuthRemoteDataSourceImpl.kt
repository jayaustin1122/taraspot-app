package com.projects.data.datasource

import com.projects.common.network.Response
import com.projects.domain.model.AuthResult
import com.projects.network.service.SignInRequest
import com.projects.network.service.SignInResponse
import com.projects.network.util.safeApiCall
import io.ktor.client.HttpClient
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.request.header
import io.ktor.http.ContentType
import io.ktor.http.contentType

class AuthRemoteDataSourceImpl(
    private val httpClient: HttpClient,
    private val baseUrl: String
) : AuthRemoteDataSource {
    override suspend fun signIn(email: String, password: String): Response<AuthResult> {
        val networkResponse = safeApiCall<SignInResponse> {
            httpClient.post("$baseUrl/api/v1/auth/sign-in/email") {
                contentType(ContentType.Application.Json)
                header("Origin", "http://localhost:5173")
                header("Connection", "close")
                setBody(SignInRequest(email, password))
            }
        }
        return when (networkResponse) {
            is Response.Success -> {
                val data = networkResponse.data?.data
                if (data != null) {
                    Response.Success(AuthResult(data.accessToken, data.refreshToken))
                } else {
                    Response.Error("Empty payload received")
                }
            }
            is Response.Error -> {
                println("AuthRemoteDataSourceImpl: Login failed: ${networkResponse.message}")
                Response.Error(networkResponse.message ?: "Authentication failed")
            }
            is Response.Loading -> {
                Response.Loading()
            }
        }

    }
}

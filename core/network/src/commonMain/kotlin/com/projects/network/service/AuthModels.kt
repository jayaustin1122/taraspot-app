package com.projects.network.service

import kotlinx.serialization.Serializable

@Serializable
data class SignInRequest(
    val email: String,
    val password: String
)

@Serializable
data class SignInData(
    val accessToken: String,
    val refreshToken: String
)


@Serializable
data class SignInResponse(
    val success: Boolean,
    val code: String,
    val message: String? = null,
    val data: SignInData
)

@Serializable
data class SignUpRequest(
    val name: String,
    val email: String,
    val password: String
)

@Serializable
data class SignUpResponse(
    val data: SignUpData
)

@Serializable
data class SignUpData(
    val accessToken: String,
    val refreshToken: String
)


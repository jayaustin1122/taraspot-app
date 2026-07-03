package com.projects.network.util

import com.projects.common.network.Response
import io.github.aakira.napier.Napier
import io.ktor.client.call.body
import io.ktor.client.statement.HttpResponse
import io.ktor.http.isSuccess

suspend inline fun <reified T> safeApiCall(
    crossinline call: suspend () -> HttpResponse
): Response<T> {
    return try {
        val response = call()
        if (response.status.isSuccess()) {
            Response.Success(response.body<T>())
        } else {
            Response.Error("Server error: ${response.status.value}")
        }
    } catch (e: Exception) {
        Napier.e(tag = "SafeApiCall", throwable = e) { "Network request failed: ${e.message}" }
        Response.Error(e.message ?: "An unknown network error occurred")
    }
}

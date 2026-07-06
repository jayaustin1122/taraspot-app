package com.projects.network.util

import io.ktor.client.HttpClient
import io.ktor.client.request.HttpRequestBuilder
import io.ktor.client.statement.HttpResponse
import io.ktor.client.request.post
import io.ktor.client.request.get
import io.ktor.client.request.put
import io.ktor.client.request.delete

class ApiClient(
    val httpClient: HttpClient,
    private val baseUrl: String
) {
    suspend fun post(path: String, block: HttpRequestBuilder.() -> Unit = {}): HttpResponse =
        httpClient.post("$baseUrl$path", block)

    suspend fun get(path: String, block: HttpRequestBuilder.() -> Unit = {}): HttpResponse =
        httpClient.get("$baseUrl$path", block)

    suspend fun put(path: String, block: HttpRequestBuilder.() -> Unit = {}): HttpResponse =
        httpClient.put("$baseUrl$path", block)

    suspend fun delete(path: String, block: HttpRequestBuilder.() -> Unit = {}): HttpResponse =
        httpClient.delete("$baseUrl$path", block)
}

package com.projects.common.network

sealed class Response<T>(val data: T? = null, val message: String? = null) {
    class Success<T>(data: T) : Response<T>(data)
    class Error<T>(message: String, data: T? = null) : Response<T>(data, message)
    class Loading<T>(data: T? = null) : Response<T>(data)
}

inline fun <T, R> Response<T>.map(transform: (T) -> R): Response<R> {
    return when (this) {
        is Response.Success -> Response.Success(transform(data!!))
        is Response.Error -> Response.Error(message ?: "Unknown error", data?.let(transform))
        is Response.Loading -> Response.Loading(data?.let(transform))
    }
}


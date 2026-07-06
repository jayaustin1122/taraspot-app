package com.projects.network

import io.github.aakira.napier.Napier
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.http.ContentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import nl.adaptivity.xmlutil.ExperimentalXmlUtilApi
import io.ktor.serialization.kotlinx.xml.xml
import nl.adaptivity.xmlutil.serialization.XML
import org.koin.dsl.module

import com.projects.network.util.ApiClient
import org.koin.core.qualifier.named

fun createHttpClient(withLog: Boolean) = HttpClient {
    if (withLog) install(Logging) {
        level = LogLevel.HEADERS
        logger = object : Logger {
            override fun log(message: String) {
                Napier.v(tag = "HttpClient", message = message)
            }
        }
    }
    install(ContentNegotiation) {
        json(Json {
            prettyPrint = true
            isLenient = true
            ignoreUnknownKeys = true
        })
        xml(contentType = ContentType.Application.Rss, format = XML {
            defaultPolicy {
                ignoreUnknownChildren()
            }
        })
    }
}

val networkModule = module {
    single { createHttpClient(withLog = true) }
    single {
        val baseUrl = getOrNull<String>(named("baseUrl")) ?: ""
        ApiClient(get(), baseUrl)
    }
}


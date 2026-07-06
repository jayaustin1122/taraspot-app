package com.projects.common.util

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
data class JwtPayload(
    val id: String,
    val email: String,
    val role: String,
    val managedLguId: String? = null,
    val imageUrl: String? = null,
    val phoneNumber: String? = null,
    val banned: Boolean = false,
    val banReason: String? = null,
    val banEndDate: String? = null,
    val iat: Long? = null,
    val exp: Long? = null,
    val aud: String? = null,
    val iss: String? = null
)

object Base64Decoder {
    private const val BASE64_ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/"

    fun decode(input: String): ByteArray {
        // Normalize Base64URL to standard Base64
        var normalized = input.replace('-', '+').replace('_', '/')
        // Pad with '=' if necessary
        val padLength = (4 - (normalized.length % 4)) % 4
        if (padLength > 0 && padLength < 4) {
            normalized += "=".repeat(padLength)
        }

        val bytes = mutableListOf<Byte>()
        var buffer = 0
        var bits = 0

        for (char in normalized) {
            if (char == '=') break
            val value = BASE64_ALPHABET.indexOf(char)
            if (value == -1) continue // Skip invalid characters

            buffer = (buffer shl 6) or value
            bits += 6

            if (bits >= 8) {
                bits -= 8
                bytes.add(((buffer shr bits) and 0xFF).toByte())
            }
        }
        return bytes.toByteArray()
    }

    fun decodeToString(input: String): String {
        return decode(input).decodeToString()
    }
}

object JwtParser {
    private val json = Json {
        ignoreUnknownKeys = true
        coerceInputValues = true
    }

    fun parse(token: String): JwtPayload? {
        return try {
            val parts = token.split(".")
            if (parts.size < 2) return null
            val payloadEncoded = parts[1]
            val payloadDecoded = Base64Decoder.decodeToString(payloadEncoded)
            json.decodeFromString<JwtPayload>(payloadDecoded)
        } catch (e: Exception) {
            println("JwtParser: Error parsing token: ${e.message}")
            null
        }
    }
}

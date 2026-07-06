package com.projects.session

import com.russhwolf.settings.Settings

class SessionManager(private val settings: Settings) {

    companion object {
        private const val KEY_AUTH_TOKEN = "auth_token"
        private const val KEY_USER_ID = "user_id"
        private const val KEY_USER_EMAIL = "user_email"
        private const val KEY_USER_ROLE = "user_role"
    }

    fun saveSession(token: String, userId: String?, email: String?, role: String?) {
        settings.putString(KEY_AUTH_TOKEN, token)
        userId?.let { settings.putString(KEY_USER_ID, it) }
        email?.let { settings.putString(KEY_USER_EMAIL, it) }
        role?.let { settings.putString(KEY_USER_ROLE, it) }
    }

    fun getAuthToken(): String? {
        val token = settings.getString(KEY_AUTH_TOKEN, "")
        return token.ifEmpty { null }
    }

    fun getUserEmail(): String? {
        val email = settings.getString(KEY_USER_EMAIL, "")
        return email.ifEmpty { null }
    }

    fun getUserRole(): String? {
        val role = settings.getString(KEY_USER_ROLE, "")
        return role.ifEmpty { null }
    }

    fun getUserId(): String? {
        val id = settings.getString(KEY_USER_ID, "")
        return id.ifEmpty { null }
    }

    fun clearSession() {
        settings.remove(KEY_AUTH_TOKEN)
        settings.remove(KEY_USER_ID)
        settings.remove(KEY_USER_EMAIL)
        settings.remove(KEY_USER_ROLE)
    }

    fun isUserLoggedIn(): Boolean {
        return getAuthToken() != null
    }
}

package com.projects.auth.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface AuthRoute {
    @Serializable data object Graph : AuthRoute
    @Serializable data object SignIn : AuthRoute
    @Serializable data object SignUp : AuthRoute
}

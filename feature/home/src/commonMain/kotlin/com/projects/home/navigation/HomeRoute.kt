package com.projects.home.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface HomeRoute {
    @Serializable data object Graph : HomeRoute
    @Serializable data object Home : HomeRoute
}

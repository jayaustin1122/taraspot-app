package com.projects.home.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import com.projects.home.presentation.HomeScreen
import com.projects.session.SessionManager
import org.koin.compose.koinInject

fun NavGraphBuilder.homeNavGraph(onLogout: () -> Unit) {
    navigation<HomeRoute.Graph>(
        startDestination = HomeRoute.Home
    ) {
        composable<HomeRoute.Home> {
            val sessionManager: SessionManager = koinInject()
            HomeScreen(
                email = sessionManager.getUserEmail(),
                onLogout = onLogout
            )
        }
    }
}

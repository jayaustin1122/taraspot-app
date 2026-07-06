package com.projects.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.projects.auth.navigation.authNavGraph
import com.projects.auth.navigation.AuthRoute
import com.projects.home.navigation.homeNavGraph
import com.projects.home.navigation.HomeRoute
import com.projects.session.SessionManager
import org.koin.compose.koinInject

@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController()
) {
    val sessionManager: SessionManager = koinInject()
    val authNav = remember(navController) { AppAuthNavigation(navController) }
    
    // Auto-detect login state
    val startDestination = if (sessionManager.isUserLoggedIn()) HomeRoute.Graph else AuthRoute.Graph

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        authNavGraph(authNav)
        homeNavGraph(
            onLogout = {
                // Clear session storage on logout
                sessionManager.clearSession()
                navController.navigate(AuthRoute.Graph) {
                    popUpTo<HomeRoute.Graph> { inclusive = true }
                }
            }
        )
    }
}

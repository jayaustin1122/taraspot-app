package com.projects.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.projects.auth.navigation.authNavGraph
import com.projects.auth.navigation.AuthRoute

@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController(),
    startDestination: Any = AuthRoute.Graph
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        authNavGraph(navController)
    }
}


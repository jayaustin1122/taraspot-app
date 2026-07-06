package com.projects.navigation

import androidx.navigation.NavHostController
import com.projects.auth.navigation.AuthNavHandler
import com.projects.auth.navigation.AuthRoute
import com.projects.home.navigation.HomeRoute

class AppAuthNavigation(
    private val navController: NavHostController
) : AuthNavHandler {

    override fun goToRegister() {
        navController.navigate(AuthRoute.SignUp)
    }

    override fun goToLogin() {
        navController.navigate(AuthRoute.SignIn) {
            popUpTo<AuthRoute.SignIn> { inclusive = false }
        }
    }

    override fun goToHome() {
        navController.navigate(HomeRoute.Graph) {
            popUpTo<AuthRoute.Graph> { inclusive = true }
        }
    }
}

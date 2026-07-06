package com.projects.auth.navigation


import androidx.navigation.NavHostController

interface AuthNavHandler {
    fun goToRegister()
    fun goToLogin()
}

class AuthNavigation(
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
}
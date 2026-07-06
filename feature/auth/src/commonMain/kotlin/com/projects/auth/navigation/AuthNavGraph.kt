package com.projects.auth.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import com.projects.auth.presentation.signin.SignInScreen
import com.projects.auth.presentation.signin.signup.SignUpScreen
import com.projects.auth.presentation.signin.SignInViewModel
import com.projects.auth.presentation.signin.signup.SignUpViewmodel
import org.koin.compose.viewmodel.koinViewModel

fun NavGraphBuilder.authNavGraph(navController: NavHostController) {
    val authNav = AuthNavigation(navController)

    navigation<AuthRoute.Graph>(
        startDestination = AuthRoute.SignIn
    ) {
        composable<AuthRoute.SignIn> {
            val viewModel: SignInViewModel = koinViewModel()
            SignInScreen(viewModel = viewModel, navController = authNav)
        }
        composable<AuthRoute.SignUp> {
            val viewModel: SignUpViewmodel = koinViewModel()
            SignUpScreen(viewModel = viewModel, navController = authNav)
        }
    }
}
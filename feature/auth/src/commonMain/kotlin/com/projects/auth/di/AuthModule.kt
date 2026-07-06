package com.projects.auth.di

import com.projects.auth.presentation.signin.SignInViewModel
import com.projects.auth.presentation.signin.signup.SignUpViewmodel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val authModule = module {
    viewModel { SignInViewModel(get(), get()) }
    viewModel { SignUpViewmodel(get(), get()) }
}

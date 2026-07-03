package com.projects.auth.di

import com.projects.auth.presentation.SignInViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val authModule = module {
    viewModel { SignInViewModel(get()) }
}

package com.projects.domain.di

import com.projects.domain.usecase.SignInUseCase
import com.projects.domain.usecase.SignUpUseCase
import org.koin.dsl.module

val domainModule = module {
    single<SignInUseCase> { SignInUseCase(get()) }
    single<SignUpUseCase> { SignUpUseCase(get()) }
}

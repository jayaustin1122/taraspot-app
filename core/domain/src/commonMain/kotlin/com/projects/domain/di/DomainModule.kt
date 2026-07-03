package com.projects.domain.di

import com.projects.domain.usecase.SignInUseCase
import com.projects.domain.usecase.SignInUseCaseImpl
import org.koin.dsl.module

val domainModule = module {
    single<SignInUseCase> { SignInUseCaseImpl(get()) }
}

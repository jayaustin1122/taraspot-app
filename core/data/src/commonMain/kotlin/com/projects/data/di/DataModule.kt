package com.projects.data.di

import com.projects.data.repository.AuthRepositoryImpl
import com.projects.domain.repository.AuthRepository
import org.koin.dsl.module

val dataModule = module {
    single<AuthRepository> { AuthRepositoryImpl(get()) }
}

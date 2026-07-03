    package com.projects.data.di

import com.projects.data.datasource.AuthRemoteDataSource
import com.projects.data.datasource.AuthRemoteDataSourceImpl
import com.projects.data.repository.AuthRepositoryImpl
import com.projects.domain.repository.AuthRepository
import org.koin.core.qualifier.named
import org.koin.dsl.module

val dataModule = module {
    single<AuthRemoteDataSource> {
        val baseUrl = getOrNull<String>(named("baseUrl")) ?: "https://api.taraspot.com"
        AuthRemoteDataSourceImpl(get(), baseUrl)
    }
    single<AuthRepository> { AuthRepositoryImpl(get()) }
}

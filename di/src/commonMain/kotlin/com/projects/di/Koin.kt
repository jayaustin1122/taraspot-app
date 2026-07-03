package com.projects.di

import com.projects.auth.di.authModule
import com.projects.database.di.databaseModule
import com.projects.datastore.di.datastoreModule
import com.projects.home.di.homeModule
import com.projects.network.di.networkModule
import com.projects.session.di.sessionModule
import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration

fun initKoin(appDeclaration: KoinAppDeclaration = {}) = startKoin {
    appDeclaration()
    modules(
        databaseModule,
        networkModule,
        datastoreModule,
        sessionModule,
        authModule,
        homeModule
    )
}

// iOS entry point helper
fun initKoin() = initKoin {}

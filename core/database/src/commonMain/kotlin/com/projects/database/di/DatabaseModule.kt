package com.projects.database.di

import com.projects.database.TaraSpotDatabase
import org.koin.core.module.Module
import org.koin.dsl.module

expect val platformDatabaseModule: Module

val databaseModule = module {
    includes(platformDatabaseModule)
    single { TaraSpotDatabase(get()) }
}

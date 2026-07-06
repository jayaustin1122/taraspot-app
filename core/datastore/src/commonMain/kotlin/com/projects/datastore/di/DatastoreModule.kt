package com.projects.datastore.di

import com.projects.datastore.AppSettings
import com.russhwolf.settings.Settings
import org.koin.dsl.module

val datastoreModule = module {
    single<Settings> { Settings() }
    single { AppSettings(get()) }
}

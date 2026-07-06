package com.projects.session.di

import com.projects.session.SessionManager
import org.koin.dsl.module

val sessionModule = module {
    single { SessionManager(get()) }
}

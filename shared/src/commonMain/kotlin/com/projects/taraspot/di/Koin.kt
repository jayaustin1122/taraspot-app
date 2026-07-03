package com.projects.taraspot.di

import org.koin.dsl.KoinAppDeclaration

fun initKoin(appDeclaration: KoinAppDeclaration = {}) = com.projects.di.initKoin(appDeclaration)

fun initKoin() = com.projects.di.initKoin()

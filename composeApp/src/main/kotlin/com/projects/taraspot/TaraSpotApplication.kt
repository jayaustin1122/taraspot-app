package com.projects.taraspot

import android.app.Application
import com.projects.di.initKoin
import org.koin.android.ext.koin.androidContext
import org.koin.core.qualifier.named
import org.koin.dsl.module

class TaraSpotApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidContext(this@TaraSpotApplication)
            modules(module {
                single(named("baseUrl")) { BuildConfig.BASE_URL }
            })
        }
    }
}

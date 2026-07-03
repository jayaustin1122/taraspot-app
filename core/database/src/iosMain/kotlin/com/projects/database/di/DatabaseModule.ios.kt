package com.projects.database.di

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.native.NativeSqliteDriver
import com.projects.database.TaraSpotDatabase
import org.koin.core.module.Module
import org.koin.dsl.module

actual val platformDatabaseModule: Module = module {
    single<SqlDriver> {
        NativeSqliteDriver(
            schema = TaraSpotDatabase.Schema,
            name = "taraspot.db"
        )
    }
}

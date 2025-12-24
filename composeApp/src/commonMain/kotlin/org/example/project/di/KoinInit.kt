package org.example.project.di

import org.koin.core.context.startKoin
import org.koin.core.module.Module

fun initKoin(vararg platformModules: Module) {
    startKoin {
        modules(
         networkModule()
        )
    }
}

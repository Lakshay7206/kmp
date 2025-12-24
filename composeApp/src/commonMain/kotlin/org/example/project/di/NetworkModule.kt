package org.example.project.di

import io.ktor.client.HttpClient
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.SupervisorJob
import org.example.project.data.repository.NewsRepository
import org.example.project.network.ApiClient
import org.example.project.network.ApiService
import org.example.project.network.ApiServiceImpl
import org.example.project.viewmodel.NewsViewModel
import org.koin.dsl.module

fun networkModule() = module {
    single {
        CoroutineScope(SupervisorJob() + Dispatchers.Main)
    }



    single {
        lazy { ApiClient().client }
    }

    single<ApiService> {
        ApiServiceImpl(get<Lazy<HttpClient>>().value)
    }



//    single<ApiService> {
//        ApiServiceImpl(get())
//    }

    single {
        NewsRepository(get())
    }

    factory {
        NewsViewModel(get(), get())
    }
}

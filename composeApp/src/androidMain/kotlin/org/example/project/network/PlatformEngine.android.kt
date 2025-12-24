package org.example.project.network

import io.ktor.client.engine.HttpClientEngine

import io.ktor.client.engine.*
import io.ktor.client.engine.okhttp.*

actual fun provideHttpClientEngine(): HttpClientEngine {
    return OkHttp.create()
}

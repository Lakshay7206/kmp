package org.example.project.network

import io.ktor.client.engine.*

expect fun provideHttpClientEngine(): HttpClientEngine

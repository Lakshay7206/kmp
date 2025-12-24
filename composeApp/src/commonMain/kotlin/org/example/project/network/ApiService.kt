package org.example.project.network

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter


interface ApiService {

    suspend fun getNews(
        query: String,
    ): NewsResponseDto
}


class ApiServiceImpl(
    private val client: HttpClient
) : ApiService {

    override suspend fun getNews(
        query: String,
    ): NewsResponseDto {

        return client.get("https://newsapi.org/v2/everything") {
            parameter("q", query)

            parameter("apiKey", "5796ce97d616447b9838dc015e111714")
        }.body()
    }
}



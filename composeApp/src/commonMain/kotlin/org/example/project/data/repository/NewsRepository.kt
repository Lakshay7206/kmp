package org.example.project.data.repository

import org.example.project.domain.model.Article
import org.example.project.domain.model.toDomain
import org.example.project.network.ApiService
import org.example.project.network.ArticleDto

class NewsRepository(
    private val apiService: ApiService
) {

    suspend fun getPopularAppleNews(): List<Article> {
        println("Calling News API")
        return apiService
            .getNews(
                query = "android",

            )
            .articles
            .map { it.toDomain() }
    }
}

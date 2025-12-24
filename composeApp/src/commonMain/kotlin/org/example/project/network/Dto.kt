package org.example.project.network

import kotlinx.serialization.Serializable

@Serializable
data class NewsResponseDto(
    val status: String = "",
    val totalResults: Int = 0,
    val articles: List<ArticleDto> = emptyList()
)
@Serializable
data class ArticleDto(
    val source: SourceDto? = null,
    val author: String? = null,
    val title: String = "",
    val description: String? = null,
    val url: String = "",
    val urlToImage: String? = null,
    val publishedAt: String = "",
    val content: String? = null
)
@Serializable
data class SourceDto(
    val id: String? = null,
    val name: String = ""
)

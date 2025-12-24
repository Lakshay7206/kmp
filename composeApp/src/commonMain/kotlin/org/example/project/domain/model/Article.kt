package org.example.project.domain.model

import org.example.project.network.ArticleDto

//data class TrashReport(
//    val id: String = "",
//    val imageUrl: Uri? = null,
//    val locationData: LocationData,
//    val isTrash: Boolean? = null,
//    val confidence: Float = 0f,
//    val timestamp: Long = System.currentTimeMillis(),
//    val userId: String = "",
//
//    )
//data class LocationData(
//    val latitude: Double,
//    val longitude: Double,
//    val address: String = ""
//)
data class Article(
    val title: String,
    val author: String?,
    val imageUrl: String?
)
fun ArticleDto.toDomain(): Article {
    return Article(
        title = title,
        author = author,
        imageUrl = urlToImage
    )
}

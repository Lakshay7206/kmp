package org.example.project.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.example.project.data.repository.NewsRepository
import org.example.project.domain.model.Article
import org.example.project.network.ArticleDto

data class NewsUiState(
    val isLoading: Boolean = false,
    val articles: List<Article> = emptyList(),
    val errorMessage: String? = null
)

class NewsViewModel(
    private val repository: NewsRepository,
   private val coroutineScope: CoroutineScope
) {

    private val _uiState = MutableStateFlow(NewsUiState())
    val uiState = _uiState.asStateFlow()

    fun loadNews() {
        _uiState.value = _uiState.value.copy(isLoading = true)

        coroutineScope.launch {
            runCatching {
                repository.getPopularAppleNews()
            }.onSuccess { articles ->
                println("VM received articles count = ${articles.size}")
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    articles = articles,
                    errorMessage = null
                )
            }.onFailure { e ->
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message ?: "Something went wrong"
                )
            }
        }
    }

}

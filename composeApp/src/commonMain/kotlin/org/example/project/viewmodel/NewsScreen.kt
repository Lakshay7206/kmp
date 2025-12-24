package org.example.project.viewmodel

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import io.ktor.client.plugins.logging.Logging
import org.koin.mp.KoinPlatform.getKoin

@Composable
fun NewsScreen(

) {
    val viewModel = remember {
        getKoin().get<NewsViewModel>()
    }
    val state by viewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadNews()
    }
    when {
        state.isLoading -> {
            Box(contentAlignment =  Alignment.Center ){
                Text("Loading...")
            }
        }
        state.errorMessage != null -> {
            Error(state.errorMessage)
        }
        state.articles.isNotEmpty() -> {
            LazyColumn {
                items(state.articles) {
                    Text(it.title)
                }
            }
        }
        else -> {
            Box(contentAlignment =  Alignment.Center ){
                Text("Empty...")
            }

        }
    }


}

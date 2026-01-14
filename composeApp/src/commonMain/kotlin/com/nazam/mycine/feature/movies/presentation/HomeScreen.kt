package com.nazam.mycine.feature.movies.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.nazam.mycine.feature.movies.presentation.component.MovieRow
import mycine.composeapp.generated.resources.Res
import mycine.composeapp.generated.resources.action_retry
import mycine.composeapp.generated.resources.home_title_trending
import org.jetbrains.compose.resources.stringResource

@Composable
fun HomeScreen(
    state: HomeUiState,
    onRetry: () -> Unit,
    onMovieClick: (movieId: Int) -> Unit
) {
    when {
        state.isLoading -> Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = androidx.compose.ui.Alignment.Center
        ) {
            CircularProgressIndicator()
        }

        state.error != null -> ErrorContent(
            message = state.error,
            onRetry = onRetry
        )

        else -> MoviesContent(state = state, onMovieClick = onMovieClick)
    }
}

@Composable
private fun ErrorContent(
    message: String,
    onRetry: () -> Unit
) {
    Column(
        Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(message)
        Spacer(Modifier.height(12.dp))
        Button(onClick = onRetry) { Text(stringResource(Res.string.action_retry)) }
    }
}

@Composable
private fun MoviesContent(
    state: HomeUiState,
    onMovieClick: (movieId: Int) -> Unit
) {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = stringResource(Res.string.home_title_trending),
            style = MaterialTheme.typography.titleLarge
        )
        Spacer(Modifier.height(12.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(state.movies) { movie ->
                MovieRow(movie = movie, onClick = onMovieClick)
            }
        }
    }
}
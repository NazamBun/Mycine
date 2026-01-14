package com.nazam.mycine.feature.movies.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import org.koin.compose.koinInject

@Composable
fun HomeRoute(
    onMovieClick: (movieId: Int) -> Unit
) {
    val vm: HomeViewModel = koinInject()
    val state = vm.state.collectAsState().value
    HomeScreen(
        state = state,
        onRetry = vm::load,
        onMovieClick = onMovieClick
    )
}
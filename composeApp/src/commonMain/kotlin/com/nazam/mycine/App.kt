package com.nazam.mycine

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import com.nazam.mycine.feature.movies.presentation.HomeRoute
import com.nazam.mycine.feature.movies.presentation.details.DetailsRoute
import org.jetbrains.compose.ui.tooling.preview.Preview

private sealed interface Screen {
    data object Home : Screen
    data class Details(val movieId: Int) : Screen
}

@Composable
@Preview
fun App() {
    MaterialTheme {
        var screen by remember { mutableStateOf<Screen>(Screen.Home) }

        when (val s = screen) {
            Screen.Home -> HomeRoute(
                onMovieClick = { id -> screen = Screen.Details(id) }
            )
            is Screen.Details -> DetailsRoute(
                movieId = s.movieId,
                onBack = { screen = Screen.Home }
            )
        }
    }
}
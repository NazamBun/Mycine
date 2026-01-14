package com.nazam.mycine.feature.movies.presentation.details

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import org.koin.compose.koinInject

@Composable
fun DetailsRoute(
    movieId: Int,
    onBack: () -> Unit
) {
    val vm: DetailsViewModel = koinInject()
    val state = vm.state.collectAsState().value

    LaunchedEffect(movieId) { vm.load(movieId) }

    DetailsScreen(
        state = state,
        onBack = onBack,
        onRetry = { vm.load(movieId) }
    )
}
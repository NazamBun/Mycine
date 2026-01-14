package com.nazam.mycine.feature.movies.presentation

import com.nazam.mycine.feature.movies.domain.model.Movie

data class HomeUiState(
    val isLoading: Boolean = false,
    val movies: List<Movie> = emptyList(),
    val error: String? = null,
)
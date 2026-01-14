package com.nazam.mycine.feature.movies.presentation.details

import com.nazam.mycine.feature.movies.domain.model.MovieDetails
import com.nazam.mycine.feature.movies.domain.model.Review

data class DetailsUiState(
    val isLoading: Boolean = false,
    val details: MovieDetails? = null,
    val reviews: List<Review> = emptyList(),
    val error: String? = null,
)
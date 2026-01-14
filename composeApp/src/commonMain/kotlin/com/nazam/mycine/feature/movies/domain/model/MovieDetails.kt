package com.nazam.mycine.feature.movies.domain.model

data class MovieDetails(
    val id: Int,
    val title: String,
    val overview: String,
    val rating: Double,
    val releaseDate: String?,
    val posterUrl: String?,
)
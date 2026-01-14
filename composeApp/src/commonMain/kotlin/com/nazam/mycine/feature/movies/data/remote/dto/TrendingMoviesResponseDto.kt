package com.nazam.mycine.feature.movies.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class TrendingMoviesResponseDto(
    val results: List<MovieDto> = emptyList()
)
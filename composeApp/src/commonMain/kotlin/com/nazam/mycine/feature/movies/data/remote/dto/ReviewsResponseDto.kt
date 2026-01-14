package com.nazam.mycine.feature.movies.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class ReviewsResponseDto(
    val results: List<ReviewDto> = emptyList()
)
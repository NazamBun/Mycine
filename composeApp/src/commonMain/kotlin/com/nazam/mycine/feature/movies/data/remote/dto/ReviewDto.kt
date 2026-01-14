package com.nazam.mycine.feature.movies.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class ReviewDto(
    val id: String,
    val author: String? = null,
    val content: String? = null,
)
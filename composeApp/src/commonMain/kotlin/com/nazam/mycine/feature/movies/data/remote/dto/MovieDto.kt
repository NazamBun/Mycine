package com.nazam.mycine.feature.movies.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class MovieDto(
    val id: Int,
    val title: String? = null,
    @SerialName("poster_path") val posterPath: String? = null,
)
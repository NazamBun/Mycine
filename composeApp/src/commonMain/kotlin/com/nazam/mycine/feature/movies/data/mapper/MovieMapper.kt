package com.nazam.mycine.feature.movies.data.mapper

import com.nazam.mycine.core.config.TmdbImageUrlBuilder
import com.nazam.mycine.feature.movies.data.remote.dto.MovieDto
import com.nazam.mycine.feature.movies.domain.model.Movie

class MovieMapper(
    private val imageUrlBuilder: TmdbImageUrlBuilder
) {
    fun toDomain(dto: MovieDto): Movie =
        Movie(
            id = dto.id,
            title = dto.title.orEmpty(),
            posterUrl = imageUrlBuilder.posterUrl(dto.posterPath)
        )
}
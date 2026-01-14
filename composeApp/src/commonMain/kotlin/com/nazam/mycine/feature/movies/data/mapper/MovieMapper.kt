package com.nazam.mycine.feature.movies.data.mapper

import com.nazam.mycine.core.config.TmdbImageUrlBuilder
import com.nazam.mycine.feature.movies.data.remote.dto.MovieDetailsDto
import com.nazam.mycine.feature.movies.data.remote.dto.MovieDto
import com.nazam.mycine.feature.movies.data.remote.dto.ReviewDto
import com.nazam.mycine.feature.movies.domain.model.Movie
import com.nazam.mycine.feature.movies.domain.model.MovieDetails
import com.nazam.mycine.feature.movies.domain.model.Review

class MovieMapper(
    private val imageUrlBuilder: TmdbImageUrlBuilder
) {
    fun toMovie(dto: MovieDto): Movie =
        Movie(
            id = dto.id,
            title = dto.title.orEmpty(),
            posterUrl = imageUrlBuilder.posterUrl(dto.posterPath)
        )

    fun toDetails(dto: MovieDetailsDto): MovieDetails =
        MovieDetails(
            id = dto.id,
            title = dto.title.orEmpty(),
            overview = dto.overview.orEmpty(),
            rating = dto.voteAverage ?: 0.0,
            releaseDate = dto.releaseDate,
            posterUrl = imageUrlBuilder.posterUrl(dto.posterPath)
        )

    fun toReview(dto: ReviewDto): Review =
        Review(
            id = dto.id,
            author = dto.author.orEmpty(),
            content = dto.content.orEmpty()
        )
}
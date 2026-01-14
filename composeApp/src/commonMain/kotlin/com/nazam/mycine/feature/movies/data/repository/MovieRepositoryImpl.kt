package com.nazam.mycine.feature.movies.data.repository

import com.nazam.mycine.core.network.ApiResult
import com.nazam.mycine.core.network.safeCall
import com.nazam.mycine.feature.movies.data.mapper.MovieMapper
import com.nazam.mycine.feature.movies.data.remote.MovieApi
import com.nazam.mycine.feature.movies.domain.model.Movie
import com.nazam.mycine.feature.movies.domain.model.MovieDetails
import com.nazam.mycine.feature.movies.domain.model.Review
import com.nazam.mycine.feature.movies.domain.repository.MovieRepository

class MovieRepositoryImpl(
    private val api: MovieApi,
    private val mapper: MovieMapper
) : MovieRepository {

    override suspend fun getTrendingMovies(): ApiResult<List<Movie>> = safeCall {
        api.getTrendingMovies().results.map(mapper::toMovie)
    }

    override suspend fun getMovieDetails(movieId: Int): ApiResult<MovieDetails> = safeCall {
        mapper.toDetails(api.getMovieDetails(movieId))
    }

    override suspend fun getMovieReviews(movieId: Int): ApiResult<List<Review>> = safeCall {
        api.getMovieReviews(movieId).results.map(mapper::toReview)
    }
}
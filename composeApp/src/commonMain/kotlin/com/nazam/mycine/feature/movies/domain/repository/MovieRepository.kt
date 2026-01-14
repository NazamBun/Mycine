package com.nazam.mycine.feature.movies.domain.repository

import com.nazam.mycine.core.network.ApiResult
import com.nazam.mycine.feature.movies.domain.model.Movie
import com.nazam.mycine.feature.movies.domain.model.MovieDetails
import com.nazam.mycine.feature.movies.domain.model.Review

interface MovieRepository {
    suspend fun getTrendingMovies(): ApiResult<List<Movie>>
    suspend fun getMovieDetails(movieId: Int): ApiResult<MovieDetails>
    suspend fun getMovieReviews(movieId: Int): ApiResult<List<Review>>
}
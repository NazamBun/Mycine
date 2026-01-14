package com.nazam.mycine.feature.movies.data.remote

import com.nazam.mycine.feature.movies.data.remote.dto.MovieDetailsDto
import com.nazam.mycine.feature.movies.data.remote.dto.ReviewsResponseDto
import com.nazam.mycine.feature.movies.data.remote.dto.TrendingMoviesResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.http.path

class MovieApi(
    private val client: HttpClient
) {
    suspend fun getTrendingMovies(): TrendingMoviesResponseDto =
        client.get { url { path("3", "trending", "movie", "day") } }.body()

    suspend fun getMovieDetails(movieId: Int): MovieDetailsDto =
        client.get { url { path("3", "movie", movieId.toString()) } }.body()

    suspend fun getMovieReviews(movieId: Int): ReviewsResponseDto =
        client.get { url { path("3", "movie", movieId.toString(), "reviews") } }.body()
}
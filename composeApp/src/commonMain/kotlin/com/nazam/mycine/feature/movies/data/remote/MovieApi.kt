package com.nazam.mycine.feature.movies.data.remote

import com.nazam.mycine.feature.movies.data.remote.dto.TrendingMoviesResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.http.path

class MovieApi(
    private val client: HttpClient
) {
    suspend fun getTrendingMovies(): TrendingMoviesResponseDto {
        // TMDB trending endpoint  [oai_citation:6‡The Movie Database (TMDB)](https://developer.themoviedb.org/reference/trending-all?utm_source=chatgpt.com)
        return client.get {
            url { path("3", "trending", "movie", "day") }
        }.body()
    }
}
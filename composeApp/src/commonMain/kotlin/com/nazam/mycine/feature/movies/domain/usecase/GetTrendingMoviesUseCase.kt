package com.nazam.mycine.feature.movies.domain.usecase

import com.nazam.mycine.feature.movies.domain.repository.MovieRepository

class GetTrendingMoviesUseCase(
    private val repository: MovieRepository
) {
    suspend fun execute() = repository.getTrendingMovies()
}
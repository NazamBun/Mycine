package com.nazam.mycine.feature.movies.domain.usecase

import com.nazam.mycine.feature.movies.domain.repository.MovieRepository

class GetMovieDetailsUseCase(
    private val repository: MovieRepository
) {
    suspend fun execute(movieId: Int) = repository.getMovieDetails(movieId)
}
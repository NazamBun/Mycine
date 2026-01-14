package com.nazam.mycine.feature.movies.domain.repository

import com.nazam.mycine.core.network.ApiResult
import com.nazam.mycine.feature.movies.domain.model.Movie

interface MovieRepository {
    suspend fun getTrendingMovies(): ApiResult<List<Movie>>
}
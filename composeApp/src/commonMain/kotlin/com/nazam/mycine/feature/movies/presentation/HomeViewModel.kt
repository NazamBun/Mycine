package com.nazam.mycine.feature.movies.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nazam.mycine.core.network.ApiResult
import com.nazam.mycine.feature.movies.domain.usecase.GetTrendingMoviesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class HomeViewModel(
    private val getTrendingMovies: GetTrendingMoviesUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(HomeUiState(isLoading = true))
    val state: StateFlow<HomeUiState> = _state

    init {
        load()
    }

    fun load() {
        _state.value = HomeUiState(isLoading = true)
        viewModelScope.launch {
            when (val result = getTrendingMovies.execute()) {
                is ApiResult.Success -> _state.value = HomeUiState(movies = result.data)
                is ApiResult.Error -> _state.value = HomeUiState(error = result.message)
            }
        }
    }
}
package com.nazam.mycine.feature.movies.presentation.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nazam.mycine.core.network.ApiResult
import com.nazam.mycine.feature.movies.domain.usecase.GetMovieDetailsUseCase
import com.nazam.mycine.feature.movies.domain.usecase.GetMovieReviewsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DetailsViewModel(
    private val getDetails: GetMovieDetailsUseCase,
    private val getReviews: GetMovieReviewsUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(DetailsUiState(isLoading = true))
    val state: StateFlow<DetailsUiState> = _state

    fun load(movieId: Int) {
        _state.value = DetailsUiState(isLoading = true)

        viewModelScope.launch {
            val detailsResult = getDetails.execute(movieId)
            val reviewsResult = getReviews.execute(movieId)

            val details = (detailsResult as? ApiResult.Success)?.data
            val reviews = (reviewsResult as? ApiResult.Success)?.data ?: emptyList()

            val error = (detailsResult as? ApiResult.Error)?.message
                ?: (reviewsResult as? ApiResult.Error)?.message

            _state.value = DetailsUiState(
                isLoading = false,
                details = details,
                reviews = reviews,
                error = error
            )
        }
    }
}
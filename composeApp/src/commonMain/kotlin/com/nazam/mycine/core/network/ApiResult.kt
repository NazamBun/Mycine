package com.nazam.mycine.core.network

sealed interface ApiResult<out T> {
    data class Success<T>(val data: T) : ApiResult<T>
    data class Error(val message: String) : ApiResult<Nothing>
}

inline fun <T> safeCall(block: () -> T): ApiResult<T> =
    try {
        ApiResult.Success(block())
    } catch (t: Throwable) {
        ApiResult.Error(t.message ?: "Unknown error")
    }
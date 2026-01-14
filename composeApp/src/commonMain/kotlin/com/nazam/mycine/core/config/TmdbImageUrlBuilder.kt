package com.nazam.mycine.core.config

class TmdbImageUrlBuilder(
    private val config: AppConfig
) {
    fun posterUrl(path: String?): String? {
        if (path.isNullOrBlank()) return null
        return config.tmdbImageBaseUrl + path
    }
}
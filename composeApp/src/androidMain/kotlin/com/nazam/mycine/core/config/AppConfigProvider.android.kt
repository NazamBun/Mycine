package com.nazam.mycine.core.config

import com.nazam.mycine.BuildConfig

actual object AppConfigProvider {
    actual fun provide(): AppConfig = AppConfig(
        tmdbBaseUrl = "api.themoviedb.org",
        tmdbImageBaseUrl = "https://image.tmdb.org/t/p/w500",
        tmdbApiKey = BuildConfig.TMDB_API_KEY
    )
}
package com.nazam.mycine.core.config

import platform.Foundation.NSBundle

actual object AppConfigProvider {
    actual fun provide(): AppConfig {
        val key = NSBundle.mainBundle.objectForInfoDictionaryKey("TMDB_API_KEY") as? String ?: ""
        return AppConfig(
            tmdbBaseUrl = "api.themoviedb.org",
            tmdbImageBaseUrl = "https://image.tmdb.org/t/p/w500",
            tmdbApiKey = key
        )
    }
}
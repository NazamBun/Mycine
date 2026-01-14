package com.nazam.mycine.core.network

import com.nazam.mycine.core.config.AppConfig
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.http.URLProtocol
import io.ktor.http.path
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

object HttpClientFactory {

    fun create(config: AppConfig): HttpClient = HttpClient {
        install(ContentNegotiation) {
            json(Json { ignoreUnknownKeys = true })
        }
        install(Logging) { level = LogLevel.INFO }

        defaultRequest {
            url {
                protocol = URLProtocol.HTTPS
                host = config.tmdbBaseUrl
                // TMDB v3 auth: api_key query param  [oai_citation:5‡The Movie Database (TMDB)](https://developer.themoviedb.org/docs/authentication-application?utm_source=chatgpt.com)
                parameters.append("api_key", config.tmdbApiKey)
            }
        }
    }
}
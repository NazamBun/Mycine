package com.nazam.mycine.di

import com.nazam.mycine.core.config.AppConfigProvider
import com.nazam.mycine.core.config.TmdbImageUrlBuilder
import com.nazam.mycine.core.network.HttpClientFactory
import com.nazam.mycine.feature.movies.data.mapper.MovieMapper
import com.nazam.mycine.feature.movies.data.remote.MovieApi
import com.nazam.mycine.feature.movies.data.repository.MovieRepositoryImpl
import com.nazam.mycine.feature.movies.domain.repository.MovieRepository
import com.nazam.mycine.feature.movies.domain.usecase.GetMovieDetailsUseCase
import com.nazam.mycine.feature.movies.domain.usecase.GetMovieReviewsUseCase
import com.nazam.mycine.feature.movies.domain.usecase.GetTrendingMoviesUseCase
import com.nazam.mycine.feature.movies.presentation.HomeViewModel
import com.nazam.mycine.feature.movies.presentation.details.DetailsViewModel
import io.ktor.client.HttpClient
import org.koin.core.context.startKoin
import org.koin.dsl.module

fun initKoin() {
    startKoin { modules(appModule) }
}

private val appModule = module {
    single { AppConfigProvider.provide() }
    single<HttpClient> { HttpClientFactory.create(get()) }

    single { TmdbImageUrlBuilder(get()) }
    single { MovieMapper(get()) }

    single { MovieApi(get()) }
    single<MovieRepository> { MovieRepositoryImpl(get(), get()) }

    factory { GetTrendingMoviesUseCase(get()) }
    factory { GetMovieDetailsUseCase(get()) }
    factory { GetMovieReviewsUseCase(get()) }

    factory { HomeViewModel(get()) }
    factory { DetailsViewModel(get(), get()) }
}
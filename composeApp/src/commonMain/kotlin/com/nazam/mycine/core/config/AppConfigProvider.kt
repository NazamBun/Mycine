package com.nazam.mycine.core.config

expect object AppConfigProvider {
    fun provide(): AppConfig
}
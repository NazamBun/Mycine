package com.nazam.mycine

import androidx.compose.ui.window.ComposeUIViewController
import com.nazam.mycine.di.initKoin

fun MainViewController() = ComposeUIViewController {
    initKoin()
    App()
}
package com.nazam.mycine

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import com.nazam.mycine.feature.movies.presentation.HomeRoute
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    MaterialTheme {
        HomeRoute()
    }
}
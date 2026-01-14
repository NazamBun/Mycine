package com.nazam.mycine.feature.movies.presentation.component

import androidx.compose.foundation.layout.BoxWithConstraintsScope
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.unit.dp
import io.kamel.core.Resource
import io.kamel.image.KamelImage
import io.kamel.image.asyncPainterResource

@Composable
fun MoviePoster(posterUrl: String?) {
    if (posterUrl.isNullOrBlank()) return

    val resource: @Composable (BoxWithConstraintsScope.() -> Resource<Painter>) = {
        asyncPainterResource(data = posterUrl)
    }

    KamelImage(
        resource = resource,
        contentDescription = null,
        modifier = Modifier.size(width = 70.dp, height = 100.dp),
        onLoading = { CircularProgressIndicator(modifier = Modifier.size(18.dp)) }
    )
}
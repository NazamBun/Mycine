package com.nazam.mycine.feature.movies.presentation.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.nazam.mycine.feature.movies.domain.model.Movie

@Composable
fun MovieRow(
    movie: Movie,
    onClick: (movieId: Int) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick(movie.id) },
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        MoviePoster(posterUrl = movie.posterUrl)
        Text(
            text = movie.title,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.weight(1f)
        )
    }
}
package com.nazam.mycine.feature.movies.presentation.details

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.nazam.mycine.feature.movies.presentation.component.MoviePoster
import mycine.composeapp.generated.resources.Res
import mycine.composeapp.generated.resources.action_back
import mycine.composeapp.generated.resources.action_retry
import mycine.composeapp.generated.resources.details_reviews_title
import mycine.composeapp.generated.resources.details_title
import mycine.composeapp.generated.resources.details_no_reviews
import org.jetbrains.compose.resources.stringResource

@Composable
fun DetailsScreen(
    state: DetailsUiState,
    onBack: () -> Unit,
    onRetry: () -> Unit
) {
    when {
        state.isLoading -> Box(Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
            CircularProgressIndicator()
        }

        state.error != null -> Column(Modifier.fillMaxSize().padding(16.dp)) {
            Text(state.error)
            Spacer(Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(onClick = onBack) { Text(stringResource(Res.string.action_back)) }
                Button(onClick = onRetry) { Text(stringResource(Res.string.action_retry)) }
            }
        }

        else -> {
            val details = state.details ?: return
            Column(Modifier.fillMaxSize().padding(16.dp)) {
                Button(onClick = onBack) { Text(stringResource(Res.string.action_back)) }

                Spacer(Modifier.height(12.dp))

                Text(stringResource(Res.string.details_title), style = MaterialTheme.typography.titleLarge)
                Spacer(Modifier.height(8.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    MoviePoster(posterUrl = details.posterUrl)
                    Column {
                        Text(details.title, style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.height(6.dp))
                        Text("⭐ ${details.rating}")
                        details.releaseDate?.let { Text("📅 $it") }
                    }
                }

                Spacer(Modifier.height(12.dp))
                Text(details.overview)

                Spacer(Modifier.height(18.dp))
                Text(stringResource(Res.string.details_reviews_title), style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(8.dp))

                if (state.reviews.isEmpty()) {
                    Text(stringResource(Res.string.details_no_reviews))
                } else {
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        items(state.reviews) { review ->
                            ReviewRow(author = review.author, content = review.content)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ReviewRow(author: String, content: String) {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(12.dp)) {
            Text(author, style = MaterialTheme.typography.titleSmall)
            Spacer(Modifier.height(6.dp))
            Text(content, maxLines = 8)
        }
    }
}
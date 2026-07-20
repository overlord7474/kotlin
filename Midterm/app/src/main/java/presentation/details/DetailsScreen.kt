package presentation.details

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import designsystem.components.AppTopBar
import coil.compose.AsyncImage
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator


@Composable
fun DetailsScreen(
    viewModel: DetailsViewModel,
    onBackClick: () -> Unit
) {

    val state by viewModel.uiState.collectAsState()

    val meal = state.meal


    when {

        state.isLoading -> {
            Scaffold(
                topBar = {
                    AppTopBar(
                        title = "Details",
                        canNavigateBack = true,
                        onBackClick = onBackClick
                    )
                }
            ) { paddingValues ->

                Text(
                    text = "",
                    modifier = Modifier.padding(paddingValues)
                )
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
        }


        meal != null -> {

            Scaffold(

                topBar = {

                    AppTopBar(
                        title = "Details",
                        canNavigateBack = true,
                        onBackClick = onBackClick
                    )

                }

            ) { paddingValues ->


                LazyColumn(
                    modifier = Modifier
                        .padding(paddingValues)
                        .fillMaxSize()
                        .padding(16.dp),

                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    item {
                        AsyncImage(
                            model = meal.imageUrl,
                            contentDescription = meal.name,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(250.dp)
                                .clip(
                                    RoundedCornerShape(16.dp)
                                ),

                            contentScale = ContentScale.Crop
                        )
                    }

                    item {
                        Spacer(
                            modifier = Modifier.height(16.dp)
                        )
                    }

                    item {
                        Text(
                            text = meal.name,
                            style = MaterialTheme.typography.headlineSmall,
                            textAlign = TextAlign.Center
                        )
                    }

                    item {
                        Spacer(
                            modifier = Modifier.height(6.dp)
                        )
                    }

                    item {
                        Text(
                            text = "${meal.category} • ${meal.area}",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }

                    item {
                        Spacer(
                            modifier = Modifier.height(26.dp)
                        )
                    }

                    item {
                        Text(
                            text = "Instructions",
                            style = MaterialTheme.typography.titleLarge,

                            modifier = Modifier
                                .fillMaxWidth()
                        )
                    }

                    item {
                        Spacer(
                            modifier = Modifier.height(6.dp)
                        )
                    }

                    item {
                        Text(
                            text = meal.instructions,
                            style = MaterialTheme.typography.bodyLarge,

                            modifier = Modifier
                                .fillMaxWidth()
                        )
                    }
                }
            }
        }


        else -> {

            Text(
                state.error ?: "Unknown error"
            )
        }
    }
}
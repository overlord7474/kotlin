package presentation.category

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Scaffold
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Alignment
import designsystem.components.AppTopBar
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.foundation.layout.fillMaxWidth



@Composable
fun CategoryScreen(
    viewModel: CategoryViewModel,
    onCategoryClick: (String) -> Unit
) {

    val state by viewModel.uiState.collectAsState()


    when {

        state.isLoading -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }


        state.error != null -> {
            Text(
                text = state.error!!
            )
        }


        else -> {

            Scaffold(

                topBar = {

                    AppTopBar(
                        title = "Home",
                        canNavigateBack = false,
                        onBackClick = {}
                    )

                }

            ) { paddingValues ->
                LazyColumn(
                    modifier = Modifier.padding(paddingValues)
                ) {

                    items(state.categories) { category ->

                        Text(
                            text = category.name,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                                .clickable {
                                    onCategoryClick(category.name)
                                },
                                textAlign = TextAlign.Center
                        )

                    }
                }
            }
        }
    }
}
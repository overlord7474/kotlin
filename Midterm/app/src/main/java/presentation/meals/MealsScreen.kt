package presentation.meals

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.foundation.clickable
import androidx.compose.material3.Scaffold
import androidx.compose.ui.unit.dp
import designsystem.components.AppTopBar


@Composable
fun MealsScreen(
    viewModel: MealsViewModel,
    onMealClick: (String) -> Unit,
    onBackClick: () -> Unit
) {

    val state by viewModel.uiState.collectAsState()

    Scaffold(

        topBar = {

            AppTopBar(
                title = "Meals",
                canNavigateBack = true,
                onBackClick = onBackClick
            )
        }

    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier.padding(paddingValues)
        ){

            items(state.meals) { meal ->

                Text(
                    text = meal.name,
                    modifier = Modifier
                        .padding(16.dp)
                        .clickable {
                            onMealClick(
                                meal.id
                            )
                        }
                )
            }
        }
    }

}
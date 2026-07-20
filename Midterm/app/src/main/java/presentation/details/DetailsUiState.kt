package presentation.details

import domain.model.Meal

data class DetailsUiState(
    val meal: Meal? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)
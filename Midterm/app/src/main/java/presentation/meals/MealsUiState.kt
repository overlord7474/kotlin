package presentation.meals

import domain.model.Meal

data class MealsUiState(
    val meals: List<Meal> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)
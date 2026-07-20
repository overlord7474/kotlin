package presentation.meals

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import domain.usecase.GetMealsByCategoryUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


class MealsViewModel(
    private val getMealsByCategoryUseCase: GetMealsByCategoryUseCase,
    private val category: String
): ViewModel() {


    private val _uiState =
        MutableStateFlow(MealsUiState())

    val uiState: StateFlow<MealsUiState> =
        _uiState.asStateFlow()


    init {
        loadMeals()
    }


    private fun loadMeals() {

        viewModelScope.launch {

            _uiState.value =
                MealsUiState(isLoading = true)


            try {

                val meals =
                    getMealsByCategoryUseCase(category)


                _uiState.value =
                    MealsUiState(
                        meals = meals
                    )


            } catch(e: Exception) {

                _uiState.value =
                    MealsUiState(
                        error = e.message
                    )
            }
        }
    }
}
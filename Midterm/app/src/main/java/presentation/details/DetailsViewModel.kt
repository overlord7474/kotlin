package presentation.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import domain.usecase.GetMealDetailsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


class DetailsViewModel(
    private val getMealDetailsUseCase: GetMealDetailsUseCase,
    private val id: String
) : ViewModel() {


    private val _uiState =
        MutableStateFlow(DetailsUiState())

    val uiState =
        _uiState.asStateFlow()


    init {
        loadMeal()
    }


    private fun loadMeal() {

        viewModelScope.launch {

            _uiState.value =
                DetailsUiState(
                    isLoading = true
                )


            try {
                val meal =
                    getMealDetailsUseCase(id)


                _uiState.value =
                    DetailsUiState(
                        meal = meal
                    )


            } catch(e: Exception) {

                _uiState.value =
                    DetailsUiState(
                        error = e.message
                    )
            }
        }
    }
}
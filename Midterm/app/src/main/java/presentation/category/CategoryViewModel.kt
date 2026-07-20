package presentation.category

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import domain.usecase.GetCategoriesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


class CategoryViewModel(
    private val getCategoriesUseCase: GetCategoriesUseCase
) : ViewModel() {


    private val _uiState = MutableStateFlow(
        CategoryUiState()
    )

    val uiState: StateFlow<CategoryUiState> =
        _uiState.asStateFlow()


    init {
        loadCategories()
    }


    private fun loadCategories() {

        viewModelScope.launch {

            _uiState.value = CategoryUiState(
                isLoading = true
            )


            try {

                val categories =
                    getCategoriesUseCase()
                println("CATEGORIES: ${categories.size}")


                _uiState.value = CategoryUiState(
                    categories = categories
                )


            } catch (e: Exception) {

                _uiState.value = CategoryUiState(
                    error = e.message
                )
            }
        }
    }
}
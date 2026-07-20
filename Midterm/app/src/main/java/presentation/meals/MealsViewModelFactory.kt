package presentation.meals

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import domain.usecase.GetMealsByCategoryUseCase


class MealsViewModelFactory(
    private val useCase: GetMealsByCategoryUseCase,
    private val category: String
) : ViewModelProvider.Factory {


    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        return MealsViewModel(
            useCase,
            category
        ) as T
    }
}
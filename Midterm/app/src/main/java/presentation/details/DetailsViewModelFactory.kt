package presentation.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import domain.usecase.GetMealDetailsUseCase


class DetailsViewModelFactory(
    private val useCase: GetMealDetailsUseCase,
    private val id: String
): ViewModelProvider.Factory {


    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        return DetailsViewModel(
            useCase,
            id
        ) as T
    }
}
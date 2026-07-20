package domain.usecase

import domain.model.Meal
import domain.repository.MealRepository

class GetMealDetailsUseCase(
    private val repository: MealRepository
) {

    suspend operator fun invoke(
        id: String
    ): Meal? {

        return repository.getMealDetails(id)
    }
}
package domain.usecase

import domain.model.Meal
import domain.repository.MealRepository

class GetMealsByCategoryUseCase(
    private val repository: MealRepository
) {

    suspend operator fun invoke(
        category: String
    ): List<Meal> {
        return repository.getMealsByCategory(category)
    }
}
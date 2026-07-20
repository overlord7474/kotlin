package domain.usecase

import domain.model.Meal
import domain.repository.MealRepository

class SearchMealsUseCase(
    private val repository: MealRepository
) {

    suspend operator fun invoke(
        query: String
    ): List<Meal> {

        return repository.searchMeals(query)
    }
}
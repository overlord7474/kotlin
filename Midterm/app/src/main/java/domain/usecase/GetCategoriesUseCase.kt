package domain.usecase

import domain.model.Category
import domain.repository.MealRepository

class GetCategoriesUseCase(
    private val repository: MealRepository
) {

    suspend operator fun invoke(): List<Category> {
        return repository.getCategories()
    }
}
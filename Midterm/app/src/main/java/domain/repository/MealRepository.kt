package domain.repository

import domain.model.Category
import domain.model.Meal

interface MealRepository {

    suspend fun getCategories(): List<Category>

    suspend fun getMealsByCategory(
        category: String
    ): List<Meal>

    suspend fun searchMeals(
        query: String
    ): List<Meal>

    suspend fun getMealDetails(
        id: String
    ): Meal?
}
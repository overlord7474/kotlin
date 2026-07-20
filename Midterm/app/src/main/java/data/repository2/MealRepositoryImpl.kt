package data.repository2

import data.mapper.toMeal
import data.remote.MealApi
import domain.model.Meal
import domain.repository.MealRepository
import data.mapper.toCategory
import domain.model.Category


class MealRepositoryImpl(
    private val api: MealApi
) : MealRepository {

    override suspend fun getCategories(): List<Category> {

        val response = api.getCategories()

        return response.categories
            .map { it.toCategory() }
    }

    override suspend fun getMealsByCategory(
        category: String
    ): List<Meal> {

        val response = api.getMealsByCategory(category)

        return response.meals
            ?.map { it.toMeal() }
            ?: emptyList()
    }


    override suspend fun searchMeals(
        query: String
    ): List<Meal> {

        val response = api.searchMeals(query)

        return response.meals
            ?.map { it.toMeal() }
            ?: emptyList()
    }


    override suspend fun getMealDetails(
        id: String
    ): Meal? {

        val response = api.getMealDetails(id)

        return response.meals
            ?.firstOrNull()
            ?.toMeal()
    }
}
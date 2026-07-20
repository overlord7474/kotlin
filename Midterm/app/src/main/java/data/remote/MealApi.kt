package data.remote

import data.dto.CategoryResponseDto
import data.dto.MealResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface MealApi {

    @GET("search.php")
    suspend fun searchMeals(
        @Query("s") query: String
    ): MealResponseDto


    @GET("lookup.php")
    suspend fun getMealDetails(
        @Query("i") id: String
    ): MealResponseDto

    @GET("categories.php")
    suspend fun getCategories(): CategoryResponseDto

    @GET("filter.php")
    suspend fun getMealsByCategory(
        @Query("c") category: String
    ): MealResponseDto
}
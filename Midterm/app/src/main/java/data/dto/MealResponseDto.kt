package data.dto

import kotlinx.serialization.Serializable

@Serializable
data class MealResponseDto(
    val meals: List<MealDto>?
)
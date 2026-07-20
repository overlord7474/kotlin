package data.dto

import kotlinx.serialization.Serializable

@Serializable
data class CategoryResponseDto(

    val categories: List<CategoryDto>
)
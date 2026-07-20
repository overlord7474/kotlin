package data.dto

import kotlinx.serialization.Serializable

@Serializable
data class CategoryDto(

    val idCategory: String,

    val strCategory: String,

    val strCategoryThumb: String,

    val strCategoryDescription: String
)
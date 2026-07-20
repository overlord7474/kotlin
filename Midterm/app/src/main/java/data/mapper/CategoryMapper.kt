package data.mapper

import data.dto.CategoryDto
import domain.model.Category

fun CategoryDto.toCategory(): Category {
    return Category(
        id = idCategory,
        name = strCategory,
        thumbnail = strCategoryThumb,
        description = strCategoryDescription
    )
}
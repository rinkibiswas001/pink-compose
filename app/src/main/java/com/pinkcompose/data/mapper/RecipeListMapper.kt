package com.pinkcompose.data.mapper

import com.pinkcompose.data.remote.dto.recipe_details.RecipeDetailsRes
import com.pinkcompose.domain.model.RecipeList

fun RecipeDetailsRes.toRecipeList(): RecipeList {
    return RecipeList(
        id = id,
        categoryId = categoryId,
        title = title,
        image = image
    )
}
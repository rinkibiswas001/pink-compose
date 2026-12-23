package com.pinkcompose.data.remote.dto.comp_res

import com.pinkcompose.data.remote.dto.login.LoginResponse
import com.pinkcompose.data.remote.dto.recipe_category.RecipeCategoryRes
import com.pinkcompose.data.remote.dto.recipe_details.RecipeDetailsRes

data class CompleteRes(
    val users: List<LoginResponse>,
    val categories: List<RecipeCategoryRes>,
    val recipes: List<RecipeDetailsRes>
)

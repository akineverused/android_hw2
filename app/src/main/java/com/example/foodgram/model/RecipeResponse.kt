package com.example.foodgram.model

data class RecipeResponse(
    val recipes: List<ApiRecipe>,
    val total: Int,
    val skip: Int,
    val limit: Int
)

data class ApiRecipe(
    val id: Int,
    val name: String,
    val ingredients: List<String>,
    val instructions: List<String>,
    val prepTimeMinutes: Int,
    val cookTimeMinutes: Int,
    val cuisine: String,
    val image: String
)
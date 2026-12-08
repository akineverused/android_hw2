package com.example.foodgram.model

data class RecipeResponse(
    val recipes: List<ApiRecipe>,
    val total: Int,
    val skip: Int,
    val limit: Int
)

data class ApiRecipe(
    val id: Int,
    val title: String,
    val description: String,
    val ingredients: List<String>,
    val instructions: List<String>,
    val prepTimeMinutes: Int,
    val cookTimeMinutes: Int,
    val category: String,
    val image: String,
    val authorId: String,
    val authorName: String
)
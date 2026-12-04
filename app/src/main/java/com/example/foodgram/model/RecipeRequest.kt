package com.example.foodgram.model

data class RecipeRequest(
    val name: String,
    val ingredients: List<String>,
    val instructions: List<String>,
    val prepTimeMinutes: Int,
    val cookTimeMinutes: Int,
    val cuisine: String,
    val image: String = ""
)
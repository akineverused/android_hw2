package com.example.foodgram.model

fun ApiRecipe.toRecipe(): Recipe {
    return Recipe(
        id = id,
        title = name,
        category = cuisine,
        cookingTimeMinutes = prepTimeMinutes + cookTimeMinutes,
        description = instructions.joinToString("\n"),
        ingredients = ingredients,
        instructions = instructions,
        imageUrl = image,
        authorId = "dummyjson",
        authorName = "DummyJSON"
    )
}
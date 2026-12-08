package com.example.foodgram.model

fun ApiRecipe.toRecipe(): Recipe {
    return Recipe(
        id = id,
        title = title,
        description = description,
        ingredients = ingredients,
        instructions = instructions,
        cookingTimeMinutes = prepTimeMinutes + cookTimeMinutes,
        category = category,
        imageUrl = image,
        authorId = authorId,
        authorName = authorName
    )
}
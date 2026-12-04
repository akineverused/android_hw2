package com.example.foodgram.ui.theme.main

import com.example.foodgram.model.Recipe

data class MainUiState(
    val allRecipes: List<Recipe> = emptyList(),
    val availableRecipes: List<Recipe> = emptyList(),
    val savedRecipes: List<Recipe> = emptyList(),
    val myRecipes: List<Recipe> = emptyList(),
    val skippedRecipes: List<Recipe> = emptyList(),
    val searchQuery: String = "",
    val selectedCategory: String = "Все",
    val selectedMaxCookingTime: Int? = null,
    val selectedRecipeForDetails: Recipe? = null,

    val averageRating: Double? = null,
    val ratingCount: Int = 0,
    val userRating: Int? = null,
    val ratingSummaries: Map<Int, Pair<Double?, Int>> = emptyMap(),

    val remoteRecipesState: RemoteRecipesState = RemoteRecipesState.Idle
)

sealed class RemoteRecipesState {

    object Idle : RemoteRecipesState()

    object Loading : RemoteRecipesState()

    data class Success(
        val recipes: List<Recipe>
    ) : RemoteRecipesState()

    data class Error(
        val message: String
    ) : RemoteRecipesState()
}
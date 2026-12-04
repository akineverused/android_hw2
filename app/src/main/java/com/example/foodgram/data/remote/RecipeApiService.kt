package com.example.foodgram.data.remote

import com.example.foodgram.model.RecipeResponse
import retrofit2.http.GET

interface RecipeApiService {

    @GET("recipes.json")
    suspend fun getRecipes(): RecipeResponse

}
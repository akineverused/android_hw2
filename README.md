# Foodgram 🍔

**Foodgram** is an interactive Android application for discovering, browsing, rating, and saving recipes. Users can explore recipes through an interactive card deck, search by title, filter by category and cooking time, view detailed cooking instructions, and add their own recipes.

Built with **Kotlin**, **Jetpack Compose**, and **Material 3**, following the **MVVM** architecture pattern.

---

## 🚀 Features

- **Interactive Recipe Deck** — Browse recipes one card at a time and save or skip recipes.
- **Recipe Search** — Find recipes by title, description, category, or author.
- **Category Filtering** — Filter recipes by category using Material 3 `FilterChip` components.
- **Cooking Time Filtering** — Find recipes based on maximum cooking time.
- **Multiple Viewing Modes** — Browse recipes in an interactive deck or a vertical list when searching or filtering.
- **Recipe Details** — View recipe descriptions, ingredients, cooking time, and step-by-step instructions in a `ModalBottomSheet`.
- **Saved Recipes** — View and manage saved recipes in the profile section.
- **Add Your Own Recipes** — Create recipes with a title, category, cooking time, description, ingredients, instructions, and an optional image.
- **Edit Recipes** — Update existing recipes and their information.
- **Delete Recipes** — Remove recipes with a confirmation dialog.
- **Recipe Validation** — Validate required fields when creating or editing recipes.
- **Recipe Ratings** — Rate recipes from 1 to 5 stars, view average ratings, and see the total number of ratings.
- **User Profiles** — View your own recipes and explore recipes associated with other authors.
- **Swipe Interactions** — Use swipe gestures to manage recipes in the feed and profile.
- **Local Data Persistence** — Store recipes and user interactions locally using Room Database.
- **REST API Integration** — Retrieve additional recipes from a remote JSON API using Retrofit and Kotlin Coroutines.
- **Loading, Success, and Error States** — Handle API request states and display the received recipes in the existing feed.
- **Reactive UI** — Update the interface in response to database and state changes using `ViewModel`, `StateFlow`, and Kotlin Flow.

## 🌐 REST API Integration

Foodgram uses two data sources:

### 1. Room Database
Room stores local application data, including:
- Locally created recipes.
- Saved and skipped recipe interactions.
- Recipe ratings.

### 2. Remote REST API
The application retrieves additional recipes from a JSON file hosted on GitHub.

**API URL:**
`https://raw.githubusercontent.com/akineverused/foodgram-recipes/refs/heads/main/recipes.json`

**HTTP Method:** `GET`

The remote JSON contains a collection of recipes with the following information:
- Recipe ID and name.
- Ingredients.
- Cooking instructions.
- Preparation and cooking time.
- Cuisine category.
- Image URL (currently empty).

Retrofit is used to make HTTP requests, while Gson converts JSON responses into Kotlin data classes.

API requests are performed asynchronously using Kotlin Coroutines. The application handles three request states:
- **Loading** — while recipes are being retrieved.
- **Success** — when recipes are successfully received.
- **Error** — when a request fails.

The API integration follows the Repository and ViewModel architecture. The UI does not make HTTP requests directly.

Remote recipes are displayed together with locally stored recipes in the existing Feed.

## 🛠 Tech Stack

- **Language:** Kotlin
- **UI Framework:** Jetpack Compose
- **Design System:** Material 3
- **Architecture:** MVVM (Model–View–ViewModel)
- **State Management:** `StateFlow`, `remember`, `rememberSaveable`
- **Database:** Room Database (SQLite)
- **Data Access:** DAO (Data Access Objects)
- **Data Layer:** Repository Pattern
- **Remote API:** Retrofit 3
- **JSON Parsing:** Gson Converter
- **Asynchronous Programming:** Kotlin Coroutines and Flow
- **Image Loading:** Coil 3
- **Navigation:** Navigation Compose
- **Build System:** Gradle

## 🏗 Project Structure

The application is organized into several main parts:

- **Model** — Application recipe models.
- **Data** — Room database configuration, entities, DAOs, and type converters.
- **Remote** — Retrofit client and API service interface.
- **Repository** — Handles local database operations and remote API requests.
- **ViewModel** — Application state and recipe-related operations, exposed through `StateFlow`.
- **Screens** — Main feed, recipe creation and editing, profiles, and recipe browsing.
- **Components** — Reusable UI elements, including recipe cards and recipe detail sheets.
- **Navigation** — Navigation between application screens.
- **UI Theme** — Application colors, typography, and Material 3 styling.

## 📱 Screenshots

|                 Main Feed                 |                   Search & Categories                   |                  Recipe Details                  |
|:-----------------------------------------:|:-------------------------------------------------------:|:------------------------------------------------:|
| ![Main Feed](screenshots/main_screen.png) | ![Search and Categories](screenshots/search_screen.png) | ![Recipe Details](screenshots/detail_screen.png) |

|                Add Recipe                 |               User Profile               |                  Saved Recipes                  |
|:-----------------------------------------:|:----------------------------------------:|:-----------------------------------------------:|
| ![Add Recipe](screenshots/add_recipe.png) | ![User Profile](screenshots/profile.png) | ![Saved Recipes](screenshots/saved_recipes.png) |

### Additional Feature: Recipe Ratings

|                  Recipe Rating                  |                 Rating on Recipe Card                 |                  Updated Rating                   |
|:-----------------------------------------------:|:-----------------------------------------------------:|:-------------------------------------------------:|
| ![Recipe Rating](screenshots/rating_detail.png) | ![Rating on Recipe Card](screenshots/rating_card.png) | ![Updated Rating](screenshots/rating_updated.png) |

## ⚙️ How to Run

1. Clone the repository:

   ```bash
   git clone https://github.com/akineverused/android_hw2.git
   ```

2. Open the project in **Android Studio**.

3. Allow Gradle to sync and download the required dependencies.

4. Start an Android emulator or connect an Android device.

5. Click **Run** in Android Studio to build and launch the application.

## 📌 Notes

- The application uses both local Room storage and a remote JSON API.
- Remote recipes are retrieved using HTTP GET requests.
- The GitHub-hosted JSON file is used as a simple remote recipe source. It is a static data source, not a backend database.
- Local recipe operations and user interactions are handled through Room, Repository, and DAO layers.
- API requests are handled through Retrofit, Repository, and ViewModel.
- The remote JSON file can be updated directly in the GitHub repository.
- An internet connection is required to retrieve remote recipes.
- Local data remains available after restarting the application.
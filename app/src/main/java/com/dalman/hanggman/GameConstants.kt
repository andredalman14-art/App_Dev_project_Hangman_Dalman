package com.dalman.hanggman

/**
 * GameConstants contains the static data and word lists used throughout the game.
 * It provides a central place to manage categories and word selection logic.
 */
object GameConstants {

    /**
     * List of animal-related words for the ANIMALS category.
     * Categorized by letter length for balance.
     */
    val animals = listOf(
        "ANT", "BAT",

        // 4-letter animals
        "BEAR", "BIRD",

        // 5-letter animals
        "CRANE", "SNAKE",

    )

    /**
     * List of country-related words for the COUNTRY category.
     * Includes various lengths from 4-letter to 8-letter countries.
     */
    val country = listOf(
        // 4-letter countries
        "IRAN", "IRAQ",
        // 5-letter countries
        "CHINA", "EGYPT",
        // 6-letter countries
        "CANADA", "FRANCE",
        // 7-letter countries
        "GERMANY",
        // 8-letter countries
        "MALAYSIA",
    )

    /**
     * List of food-related words for the FOOD category.
     * Focuses primarily on shorter, common food items.
     */
    val food = listOf(
        "PEAR",
        // Vegetables
        "CORN",
        // Grains & baked
        "RICE",
        // Proteins
        "BEEF",
        // Dairy
        "MILK",
        // Drinks
        "SODA",
        // Condiments & herbs
        "SALT",
        // Snacks & extras
        "NUTS",
        // Easy bonus words
        "OATS"
    )

    /**
     * Defines the available game categories.
     * RANDOM allows picking from any of the other three lists.
     */
    enum class Category {
        ANIMALS,
        COUNTRY,
        FOOD,
        RANDOM
    }

    /**
     * Selects a random word from the specified category.
     * Logic: Uses a when expression to return a random element from the corresponding list.
     */
    fun getRandomWord(category: Category = Category.RANDOM): String {
        return when (category) {
            Category.ANIMALS -> animals.random()
            Category.COUNTRY -> country.random()
            Category.FOOD -> food.random()
            Category.RANDOM -> listOf(animals, country, food).random().random()
        }
    }
}

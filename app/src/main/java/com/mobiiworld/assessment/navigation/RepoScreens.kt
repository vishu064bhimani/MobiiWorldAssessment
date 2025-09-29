package com.mobiiworld.assessment.navigation

enum class RepoScreens {
    HomeScreen,
    DetailsScreen;

    companion object {
        fun fromRoute(route: String?): RepoScreens = when (route?.substringBefore("/")) {
            HomeScreen.name -> HomeScreen
            DetailsScreen.name -> DetailsScreen
            null -> HomeScreen
            else -> throw IllegalArgumentException("Route $route not found")
        }
    }
}

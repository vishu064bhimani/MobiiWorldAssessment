package com.mobiiworld.assessment.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.mobiiworld.assessment.ui.screens.DetailsScreen
import com.mobiiworld.assessment.ui.screens.HomeScreen


@Composable
fun RepoNavigation()
{
    val navController = rememberNavController()
    NavHost(navController, startDestination = RepoScreens.HomeScreen.name)
    {
        composable(RepoScreens.HomeScreen.name) {
            HomeScreen(navController)
        }

        composable(RepoScreens.DetailsScreen.name + "/{id}",
            arguments = listOf(navArgument(name = "id"){type = NavType.LongType})) {
            backStackEntry ->
            DetailsScreen(navController,backStackEntry.arguments?.getLong("id"))
        }
    }
}
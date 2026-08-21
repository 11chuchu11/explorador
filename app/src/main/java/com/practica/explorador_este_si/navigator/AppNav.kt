package com.practica.explorador_este_si.navigator

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.practica.explorador_este_si.ui.screens.CharacterDetail.CharacterDetailRoute
import com.practica.explorador_este_si.ui.screens.CharacterListScreen.CharacterListRoute
import com.practica.explorador_este_si.ui.screens.favourites.FavoritesRoute

private const val ID_ARG = "id"

@Composable
fun AppNav () {
    val navController = rememberNavController()

    NavHost(navController, startDestination = Routes.LIST){
        composable(Routes.LIST) {
            CharacterListRoute({id -> navController.navigate("detail/${id}")}, onViewFavourites = {
                navController.navigate(
                    "favourites"
                )
            })
        }
        composable  (Routes.DETAIL, arguments = listOf(navArgument(ID_ARG) { type = NavType.LongType })
        ) {
            backStackEntry ->
            val id = backStackEntry.arguments?.getLong(ID_ARG) ?: -1L
            CharacterDetailRoute(id)
        }
        composable(Routes.FAVOURITES) {
            FavoritesRoute(onCharacterClick = { id -> navController.navigate("detail/$id") })
        }
    }

}
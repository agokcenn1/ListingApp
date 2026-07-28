package com.asis.listingapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.asis.listingapp.ui.characters.CharacterListScreen
import com.asis.listingapp.ui.detail.CharacterDetailScreen

@Composable
fun AppNavigation(modifier: Modifier= Modifier){
    val navController=rememberNavController()
    NavHost(
        navController=navController,
        startDestination = "list",
        modifier=modifier
    ){
        composable (route="list"){
            CharacterListScreen(
                onCharacterClick = {characterId ->
                    navController.navigate("detail/$characterId")
                }
            )
        }
        composable(
            route="detail/{id}",
            arguments = listOf(
                navArgument("id"){type= NavType.IntType}
            )
        ){
            CharacterDetailScreen(
                onBack = {navController.popBackStack()}
            )
        }

    }
}
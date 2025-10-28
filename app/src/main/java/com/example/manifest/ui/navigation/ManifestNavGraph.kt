package com.example.manifest.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.manifest.ui.home.HomeDestination
import com.example.manifest.ui.home.HomeScreen
import com.example.manifest.ui.item.ItemDetailsDestination
import com.example.manifest.ui.item.ItemDetailsScreen
import com.example.manifest.ui.item.ItemEditDestination
import com.example.manifest.ui.item.ItemEditScreen
import com.example.manifest.ui.item.ItemEntryDestination
import com.example.manifest.ui.item.ItemEntryScreen

@Composable
fun ManifestNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = HomeDestination.route,
        modifier = modifier
    ) {
        composable(route = HomeDestination.route){
            HomeScreen(
                navigationToItemEntry = { navController.navigate(ItemEntryDestination.route) },
                navigationToItemUpdate = { navController.navigate("${ItemDetailsDestination.route}/${it}") }
            )
        }
        composable(route = ItemEntryDestination.route) {
            ItemEntryScreen(
                navigateBack = { navController.popBackStack() },
                onNavigateUp = { navController.navigateUp() }
            )
        }
        composable(
            route = ItemDetailsDestination.routeWithArgs,
            arguments = listOf(navArgument(ItemDetailsDestination.itemIdArg){
                type = NavType.IntType
            })
        ){
            ItemDetailsScreen(
                navigateToEditItem = { navController.navigate("${ItemEditDestination.route}/$it") },
                navigateBack = { navController.popBackStack() },
            )
        }
        composable(
            route = ItemEditDestination.routeWithArgs,
            arguments = listOf(navArgument(ItemEditDestination.itemIdArg){
                type = NavType.IntType
            })
        ){
            ItemEditScreen(
                navigateBack = { navController.popBackStack() },
                onNavigateUp = { navController.navigateUp() }
            )
        }
    }
}
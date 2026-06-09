package com.example.pokedex.presenter

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import com.example.pokedex.presenter.ui.screen.Detail.PokemonDetailContent
import com.example.pokedex.presenter.ui.screen.Home.MainHomeContent
import com.example.pokedex.presenter.ui.screen.Home.action.HomeAction
import com.example.pokedex.presenter.ui.screen.Home.viewmodel.HomeViewModel

@Composable
fun AppNavigation(){
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = "main_graph"
    ) {
        navigation(
            startDestination = "home",
            route = "main_graph"
        ) {
            composable("home") { backStackEntry ->
                val parentEntry = remember(backStackEntry) {
                    navController.getBackStackEntry("main_graph")
                }
                val homeViewModel: HomeViewModel = hiltViewModel(parentEntry)
                val lifecycleOwner = LocalLifecycleOwner.current
                LaunchedEffect(lifecycleOwner) {
                    lifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.RESUMED) {
                        homeViewModel.action(HomeAction.ClearSelectedPokemon)
                    }
                }

                MainHomeContent(
                    homeViewModel,
                    onClick = { pokemon ->
                        homeViewModel.action(HomeAction.SelectPokemon(pokemon))
                        navController.navigate("details")
                    }
                )
            }

            composable("details") { backStackEntry ->
                val parentEntry = remember(backStackEntry) {
                    navController.getBackStackEntry("main_graph")
                }

                val viewModel: HomeViewModel = hiltViewModel(parentEntry)

                PokemonDetailContent(
                    viewModel,
                    onBack = {
                        navController.popBackStack()
                    },
                    pokemonId = viewModel.selectedPokemon.collectAsState().value.id ?: 0
                )
            }
        }
    }
}


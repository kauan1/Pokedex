package com.example.pokedex.presenter.ui.screen.Home.state

import com.example.pokedex.domain.remote.model.Pokemon

data class HomeState(
    val isLoading: Boolean = false,
    val pokemonList: List<Pokemon> = emptyList(),
    val searchText: String = ""
)
package com.example.pokedex.presenter.ui.screen.Home.action

import com.example.pokedex.domain.remote.model.Pokemon

sealed class HomeAction {

    data object GetPokemonList : HomeAction()
    data object ClearSelectedPokemon : HomeAction()
    data class UpdateSearch(val search: String) : HomeAction()
    data class SelectPokemon(val pokemon: Pokemon) : HomeAction()

}
package com.example.pokedex.presenter.ui.screen.Home.viewmodel

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pokedex.domain.remote.model.Pokemon
import com.example.pokedex.domain.remote.usecase.GetPokemonListUseCase
import com.example.pokedex.presenter.ui.screen.Home.action.HomeAction
import com.example.pokedex.presenter.ui.screen.Home.state.HomeState
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getPokemonListUseCase: GetPokemonListUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(HomeState())
    val state: StateFlow<HomeState> = _state

    private val _selectedPokemon = MutableStateFlow(Pokemon())
    val selectedPokemon: StateFlow<Pokemon> = _selectedPokemon

    init {
        action(HomeAction.GetPokemonList)
    }

    fun action(action: HomeAction){
        when (action) {
            is HomeAction.GetPokemonList -> {
                _state.update { currentState ->
                    currentState.copy(
                        isLoading = true
                    )
                }
                getPokemonList()
            }
            is HomeAction.UpdateSearch -> {
                _state.update { currentState ->
                    currentState.copy(
                        searchText = action.search
                    )
                }
            }
            is HomeAction.SelectPokemon -> {
                _selectedPokemon.value = action.pokemon
            }

            is HomeAction.ClearSelectedPokemon -> {
                _selectedPokemon.value = Pokemon()
            }

        }
    }

    private fun getPokemonList(){
        viewModelScope.launch {
            val response = getPokemonListUseCase(0,151)
            _state.update { currentState ->
                currentState.copy(
                    isLoading = false,
                    pokemonList = response
                )
            }
        }
    }

}
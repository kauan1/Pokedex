package com.example.pokedex.domain.remote.repository

import com.example.pokedex.data.remote.model.PokemonInfoResponse

interface PokemonRemoteRepository {

    suspend fun getPokemonList(offset: Int, limit: Int) : List<PokemonInfoResponse>
    suspend fun getPokemonDescription(pokemonID: Int) : String
}
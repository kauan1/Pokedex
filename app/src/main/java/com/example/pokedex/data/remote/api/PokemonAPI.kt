package com.example.pokedex.data.remote.api

import com.example.pokedex.data.remote.model.PokemonDescriptionResponse
import com.example.pokedex.data.remote.model.PokemonInfoResponse
import com.example.pokedex.data.remote.model.PokemonListResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface PokemonAPI {

    @GET("pokemon")
    suspend fun getPokemonList(
        @Query("offset") offset: Int,
        @Query("limit") limit: Int
    ): PokemonListResponse

    @GET("pokemon/{pokemonID}")
    suspend fun getPokemonInfo(
        @Path("pokemonID") pokemonID: Int
    ): PokemonInfoResponse

    @GET("pokemon-species/{pokemonID}")
    suspend fun getPokemonDescription(
        @Path("pokemonID") pokemonID: Int
    ): PokemonDescriptionResponse

}
package com.example.pokedex.data.remote.model

data class PokemonListResponse(
    val next: String?,
    val previous: String?,
    val results: List<Result>
)
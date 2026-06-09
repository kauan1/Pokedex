package com.example.pokedex.data.remote.model

data class PokemonInfoResponse(
    val abilities: List<Ability>? = listOf(),
    val height: Int? = 0,
    val id: Int? = 0,
    val name: String? = "",
    val sprites: Sprites? = Sprites(),
    val stats: List<StatResponse>? = listOf(),
    val types: List<Type>? = listOf(),
    val weight: Int? = 0
)
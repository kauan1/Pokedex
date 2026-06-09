package com.example.pokedex.domain.remote.model

import com.example.pokedex.utils.PokemonTypes

data class Pokemon(
    val abilities: List<String>? = listOf(),
    val height: Int? = 0,
    val id: Int? = 0,
    val name: String? = "",
    val image: String? = "",
    val stats: List<Stat>? = listOf(),
    val types: List<PokemonTypes>? = listOf(),
    val weight: Int? = 0
)

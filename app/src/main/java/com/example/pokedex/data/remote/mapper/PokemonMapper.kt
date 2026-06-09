package com.example.pokedex.data.remote.mapper

import com.example.pokedex.data.remote.model.PokemonInfoResponse
import com.example.pokedex.domain.remote.model.Pokemon
import com.example.pokedex.domain.remote.model.Stat
import com.example.pokedex.utils.PokemonTypes

fun PokemonInfoResponse.toDomain(): Pokemon{
    return Pokemon(
        abilities = abilities?.mapNotNull { ability ->
            ability.ability?.name
        },
        height = height,
        id = id,
        name = name,
        image = sprites?.front_default,
        stats = stats?.map { stat ->
            Stat(
                baseStat = stat.base_stat,
                stat = stat.stat?.name
            )
        },
        types = types?.map { type ->
            PokemonTypes.fromString(type.type?.name)
        } ?: listOf(PokemonTypes.Normal),
        weight = weight
    )
}
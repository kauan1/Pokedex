package com.example.pokedex.data.remote.model

data class Ability(
    val ability: AbilityX? = AbilityX(),
    val is_hidden: Boolean? = false,
    val slot: Int? = 0
)
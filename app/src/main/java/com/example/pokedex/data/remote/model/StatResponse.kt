package com.example.pokedex.data.remote.model

data class StatResponse(
    val base_stat: Int? = 0,
    val effort: Int? = 0,
    val stat: StatX? = StatX()
)
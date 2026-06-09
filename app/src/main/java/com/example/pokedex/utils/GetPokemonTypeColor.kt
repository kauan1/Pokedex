package com.example.pokedex.utils

import androidx.compose.ui.graphics.Color

fun getPokemonTypeColor(type: PokemonTypes): Color{
    return when (type){
        PokemonTypes.Normal -> Color(0xFFAAA67F)
        PokemonTypes.Fighting -> Color(0xFFC12239)
        PokemonTypes.Flying -> Color(0xFFA891EC)
        PokemonTypes.Ground -> Color(0xFFDEC16B)
        PokemonTypes.Poison -> Color(0xFFA43E9E)
        PokemonTypes.Rock -> Color(0xFFB69E31)
        PokemonTypes.Bug -> Color(0xFFA7B723)
        PokemonTypes.Ghost -> Color(0xFF70559B)
        PokemonTypes.Steel -> Color(0xFFB7B9D0)
        PokemonTypes.Fire -> Color(0xFFF57D31)
        PokemonTypes.Water -> Color(0xFF6493EB)
        PokemonTypes.Grass -> Color(0xFF74CB48)
        PokemonTypes.Electric -> Color(0xFFF9CF30)
        PokemonTypes.Psychic -> Color(0xFFFB5584)
        PokemonTypes.Ice -> Color(0xFF9AD6DF)
        PokemonTypes.Dragon -> Color(0xFF7037FF)
        PokemonTypes.Dark -> Color(0xFF75574C)
        PokemonTypes.Fairy -> Color(0xFFE69EAC)
        PokemonTypes.Default -> Color(0xFFDC0A2D)
    }
}
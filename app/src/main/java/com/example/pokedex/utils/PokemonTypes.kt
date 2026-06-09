package com.example.pokedex.utils

enum class PokemonTypes {
    Normal,
    Fighting,
    Flying,
    Ground,
    Poison,
    Rock,
    Bug,
    Ghost,
    Steel,
    Fire,
    Water,
    Grass,
    Electric,
    Psychic,
    Ice,
    Dragon,
    Dark,
    Fairy,
    Default;

    companion object {
        fun fromString(value: String?): PokemonTypes {
            return entries.find {
                it.name.equals(value, ignoreCase = true)
            } ?: Normal
        }
    }

}
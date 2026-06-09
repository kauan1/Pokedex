package com.example.pokedex.domain.remote.usecase

import com.example.pokedex.data.remote.mapper.toDomain
import com.example.pokedex.domain.remote.model.Pokemon
import com.example.pokedex.domain.remote.repository.PokemonRemoteRepository
import javax.inject.Inject

class GetPokemonListUseCase @Inject constructor(
    private val repository: PokemonRemoteRepository
) {

    suspend operator fun invoke(offset: Int, limit: Int) : List<Pokemon>{
        return repository.getPokemonList(offset, limit).map { pokemonInfo ->
            pokemonInfo.toDomain()
        }
    }

}
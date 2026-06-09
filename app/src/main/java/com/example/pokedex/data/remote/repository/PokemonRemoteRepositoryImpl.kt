package com.example.pokedex.data.remote.repository

import com.example.pokedex.data.remote.api.PokemonAPI
import com.example.pokedex.data.remote.model.PokemonInfoResponse
import com.example.pokedex.domain.remote.repository.PokemonRemoteRepository
import com.example.pokedex.utils.extractPokemonId
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import javax.inject.Inject

class PokemonRemoteRepositoryImpl @Inject constructor(
    private val pokemonAPI: PokemonAPI
): PokemonRemoteRepository {
    override suspend fun getPokemonList(
        offset: Int,
        limit: Int
    ): List<PokemonInfoResponse> {
        val response = pokemonAPI.getPokemonList(offset,limit)
        val pokemonList = coroutineScope {
            response.results.map { pokemon ->
                async {
                    if (pokemon.url.isNotBlank()) {
                        val id = extractPokemonId(pokemon.url)
                        pokemonAPI.getPokemonInfo(id)
                    } else null
                }
            }.awaitAll().filterNotNull()
        }
        return pokemonList
    }

    override suspend fun getPokemonDescription(pokemonID: Int): String {
        val response = pokemonAPI.getPokemonDescription(pokemonID)
        val descriptionList = response.flavor_text_entries.filter { desc ->
            desc.language.name == "en"
        }

        if (descriptionList.isNotEmpty()){
            return descriptionList[0].flavor_text
        }
        return ""
    }
}
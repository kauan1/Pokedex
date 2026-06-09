package com.example.pokedex.di

import com.example.pokedex.data.remote.repository.PokemonRemoteRepositoryImpl
import com.example.pokedex.domain.remote.repository.PokemonRemoteRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class DomainModule {

    @Binds
    abstract fun bindsPokemonRemoteRepositoryImpl(
        pokemonRemoteRepositoryImpl: PokemonRemoteRepositoryImpl
    ): PokemonRemoteRepository

}
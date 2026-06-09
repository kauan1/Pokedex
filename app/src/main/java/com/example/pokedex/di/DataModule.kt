package com.example.pokedex.di

import com.example.pokedex.data.remote.api.PokemonAPI
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit

@Module
@InstallIn(SingletonComponent::class)
class DataModule {

    @Provides
    fun providesPokemonAPI(
        retrofit: Retrofit
    ): PokemonAPI{
        return retrofit.create(PokemonAPI::class.java)
    }

}
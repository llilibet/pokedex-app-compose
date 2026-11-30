package com.example.pokedexapp.domain.repository

import androidx.paging.PagingData
import com.example.pokedexapp.domain.model.Pokemon
import com.example.pokedexapp.domain.model.PokemonDetalhe
import kotlinx.coroutines.flow.Flow

interface PokemonRepository {
    fun listarPaginado(): Flow<PagingData<Pokemon>>
    suspend fun buscarDetalhe(nome: String): PokemonDetalhe

    fun listarFavoritos(): Flow<List<Pokemon>>
    fun ehFavorito(nome: String): Flow<Boolean>
    suspend fun favoritar(pokemon: Pokemon)
    suspend fun desfavoritar(pokemon: Pokemon)
}


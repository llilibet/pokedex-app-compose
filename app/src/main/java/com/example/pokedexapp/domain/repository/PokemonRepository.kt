package com.example.pokedexapp.domain.repository

import com.example.pokedexapp.domain.model.Pokemon
import com.example.pokedexapp.domain.model.PokemonDetalhe

interface PokemonRepository {
    suspend fun listar(limite: Int, offset: Int): List<Pokemon>
    suspend fun buscarDetalhe(nome: String): PokemonDetalhe
}
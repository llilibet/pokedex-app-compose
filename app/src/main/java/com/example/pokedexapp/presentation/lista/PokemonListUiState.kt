package com.example.pokedexapp.presentation.lista

import androidx.annotation.StringRes
import com.example.pokedexapp.domain.model.Pokemon

sealed interface PokemonListUiState {
    object Loading : PokemonListUiState
    data class Success(val pokemons: List<Pokemon>) : PokemonListUiState
    data class Error(@StringRes val mensagem: Int) : PokemonListUiState
}

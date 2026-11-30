package com.example.pokedexapp.presentation.detalhe

import androidx.annotation.StringRes
import com.example.pokedexapp.domain.model.PokemonDetalhe

sealed interface PokemonDetalheUiState {
    object Loading : PokemonDetalheUiState
    data class Success(val detalhe: PokemonDetalhe) : PokemonDetalheUiState
    data class Error(@StringRes val mensagem: Int) : PokemonDetalheUiState
}
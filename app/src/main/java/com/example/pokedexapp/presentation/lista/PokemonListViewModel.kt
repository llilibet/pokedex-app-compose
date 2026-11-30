package com.example.pokedexapp.presentation.lista

import com.example.pokedexapp.R
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pokedexapp.domain.usecase.ListarPokemonsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.IOException
import javax.inject.Inject

@HiltViewModel
class PokemonListViewModel @Inject constructor(
    private val listarPokemons: ListarPokemonsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<PokemonListUiState>(PokemonListUiState.Loading)
    val uiState: StateFlow<PokemonListUiState> = _uiState.asStateFlow()

    init {
        carregar()
    }

    fun carregar() {
        viewModelScope.launch {
            _uiState.value = PokemonListUiState.Loading
            try {
                _uiState.value = PokemonListUiState.Success(listarPokemons())
            } catch (e: IOException) {
                _uiState.value = PokemonListUiState.Error(R.string.erro_conexao)
            } catch (e: Exception) {
                _uiState.value = PokemonListUiState.Error(R.string.erro_generico)
            }
        }
    }
}
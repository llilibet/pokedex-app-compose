package com.example.pokedexapp.presentation.detalhe

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pokedexapp.R
import com.example.pokedexapp.domain.usecase.BuscarDetalheUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.IOException
import javax.inject.Inject


@HiltViewModel
class PokemonDetalheViewModel @Inject constructor(
    private val buscarDetalhe: BuscarDetalheUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val nome: String = checkNotNull(savedStateHandle["nome"])

    private val _uiState = MutableStateFlow<PokemonDetalheUiState>(PokemonDetalheUiState.Loading)
    val uiState: StateFlow<PokemonDetalheUiState> = _uiState.asStateFlow()

    init {
        carregar()
    }

    fun carregar() {
        viewModelScope.launch {
            _uiState.value = PokemonDetalheUiState.Loading
            try {
                _uiState.value = PokemonDetalheUiState.Success(buscarDetalhe(nome))
            } catch (e: IOException) {
                _uiState.value = PokemonDetalheUiState.Error(R.string.erro_conexao)
            } catch (e: Exception) {
                _uiState.value = PokemonDetalheUiState.Error(R.string.erro_generico)
            }
        }
    }
}
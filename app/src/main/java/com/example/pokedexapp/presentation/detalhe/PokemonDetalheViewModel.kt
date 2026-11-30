package com.example.pokedexapp.presentation.detalhe

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pokedexapp.R
import com.example.pokedexapp.domain.model.Pokemon
import com.example.pokedexapp.domain.usecase.AlternarFavoritoUseCase
import com.example.pokedexapp.domain.usecase.BuscarDetalheUseCase
import com.example.pokedexapp.domain.usecase.ObservarFavoritoUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.io.IOException
import javax.inject.Inject


@HiltViewModel
class PokemonDetalheViewModel @Inject constructor(
    private val buscarDetalhe: BuscarDetalheUseCase,
    private val alternarFavorito: AlternarFavoritoUseCase,
    observarFavorito: ObservarFavoritoUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val nome: String = checkNotNull(savedStateHandle["nome"])

    private val _uiState = MutableStateFlow<PokemonDetalheUiState>(PokemonDetalheUiState.Loading)
    val uiState: StateFlow<PokemonDetalheUiState> = _uiState.asStateFlow()

    val ehFavorito: StateFlow<Boolean> = observarFavorito(nome)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    init {
        carregar()
    }

    fun onFavoritoClick() {
        val estado = _uiState.value
        if (estado is PokemonDetalheUiState.Success) {
            val detalhe = estado.detalhe
            viewModelScope.launch {
                alternarFavorito(
                    pokemon = Pokemon(
                        id = detalhe.id,
                        nome = detalhe.nome,
                        imagemUrl = detalhe.imagemUrl
                    ),
                    ehFavorito = ehFavorito.value
                )
            }
        }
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
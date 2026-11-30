package com.example.pokedexapp.presentation.favoritos

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pokedexapp.domain.model.Pokemon
import com.example.pokedexapp.domain.usecase.ListarFavoritosUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class FavoritosViewModel @Inject constructor(
    listarFavoritos: ListarFavoritosUseCase
) : ViewModel() {

    val favoritos: StateFlow<List<Pokemon>> = listarFavoritos()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
}
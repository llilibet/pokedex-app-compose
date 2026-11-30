package com.example.pokedexapp.presentation.lista

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.pokedexapp.domain.model.Pokemon
import com.example.pokedexapp.domain.usecase.ListarPokemonsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

@HiltViewModel
class PokemonListViewModel @Inject constructor(
    listarPokemons: ListarPokemonsUseCase
) : ViewModel() {

    val pokemons: Flow<PagingData<Pokemon>> = listarPokemons().cachedIn(viewModelScope)
}

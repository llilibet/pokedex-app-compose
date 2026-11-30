package com.example.pokedexapp.domain.usecase

import com.example.pokedexapp.domain.model.Pokemon
import com.example.pokedexapp.domain.repository.PokemonRepository
import javax.inject.Inject

class ListarPokemonsUseCase @Inject constructor(
    private val repository: PokemonRepository
) {
    suspend operator fun invoke(limite: Int = 151, offset: Int = 0): List<Pokemon> =
        repository.listar(limite, offset)
}
package com.example.pokedexapp.domain.usecase

import com.example.pokedexapp.domain.model.PokemonDetalhe
import com.example.pokedexapp.domain.repository.PokemonRepository
import javax.inject.Inject

class BuscarDetalheUseCase @Inject constructor(
    private val repository: PokemonRepository
) {
    suspend operator fun invoke(nome: String): PokemonDetalhe =
        repository.buscarDetalhe(nome)
}
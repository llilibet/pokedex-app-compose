package com.example.pokedexapp.domain.usecase

import com.example.pokedexapp.domain.model.Pokemon
import com.example.pokedexapp.domain.repository.PokemonRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ListarFavoritosUseCase @Inject constructor(
    private val repository: PokemonRepository
) {
    operator fun invoke(): Flow<List<Pokemon>> = repository.listarFavoritos()
}

class ObservarFavoritoUseCase @Inject constructor(
    private val repository: PokemonRepository
) {
    operator fun invoke(nome: String): Flow<Boolean> = repository.ehFavorito(nome)
}

class AlternarFavoritoUseCase @Inject constructor(
    private val repository: PokemonRepository
) {
    suspend operator fun invoke(pokemon: Pokemon, ehFavorito: Boolean) {
        if (ehFavorito) {
            repository.desfavoritar(pokemon)
        } else {
            repository.favoritar(pokemon)
        }
    }
}
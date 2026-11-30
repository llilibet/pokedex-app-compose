package com.example.pokedexapp.data.repository

import com.example.pokedexapp.data.remote.PokeApi
import com.example.pokedexapp.domain.model.Atributo
import com.example.pokedexapp.domain.model.Pokemon
import com.example.pokedexapp.domain.model.PokemonDetalhe
import com.example.pokedexapp.domain.repository.PokemonRepository
import javax.inject.Inject

class PokemonRepositoryImpl @Inject constructor(
    private val api: PokeApi
) : PokemonRepository {

    override suspend fun listar(limite: Int, offset: Int): List<Pokemon> =
        api.listar(limite, offset).results.map { dto ->
            val id = dto.url.trimEnd('/').substringAfterLast('/').toInt()
            Pokemon(
                id = id,
                nome = dto.name.replaceFirstChar { it.uppercase() },
                imagemUrl = imagemDoPokemon(id)
            )
        }

    override suspend fun buscarDetalhe(nome: String): PokemonDetalhe {
        val dto = api.buscarDetalhe(nome.lowercase())
        return PokemonDetalhe(
            id = dto.id,
            nome = dto.name.replaceFirstChar { it.uppercase() },
            imagemUrl = imagemDoPokemon(dto.id),
            tipos = dto.types.map { slot -> slot.type.name },
            alturaMetros = dto.height / 10.0,
            pesoKg = dto.weight / 10.0,
            atributos = dto.stats.map { slot ->
                Atributo(nome = slot.stat.name, valor = slot.baseStat)
            }
        )
    }

    private fun imagemDoPokemon(id: Int): String =
        "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/$id.png"
}

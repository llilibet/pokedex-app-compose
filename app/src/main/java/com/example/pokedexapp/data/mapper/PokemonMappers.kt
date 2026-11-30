package com.example.pokedexapp.data.mapper

import com.example.pokedexapp.data.local.FavoritoEntity
import com.example.pokedexapp.data.local.PokemonDetalheEntity
import com.example.pokedexapp.data.local.PokemonEntity
import com.example.pokedexapp.data.remote.NamedResourceDto
import com.example.pokedexapp.domain.model.Atributo
import com.example.pokedexapp.domain.model.Pokemon
import com.example.pokedexapp.domain.model.PokemonDetalhe

fun imagemDoPokemon(id: Int): String =
    "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/$id.png"

fun NamedResourceDto.toEntity(): PokemonEntity {
    val id = url.trimEnd('/').substringAfterLast('/').toInt()
    return PokemonEntity(
        id = id,
        nome = name.replaceFirstChar { it.uppercase() },
        imagemUrl = imagemDoPokemon(id)
    )
}

fun PokemonEntity.toDomain(): Pokemon =
    Pokemon(id = id, nome = nome, imagemUrl = imagemUrl)

// Detalhe (cache offline)
fun PokemonDetalhe.toEntity(): PokemonDetalheEntity =
    PokemonDetalheEntity(
        id = id,
        nome = nome,
        imagemUrl = imagemUrl,
        tipos = tipos.joinToString(","),
        alturaMetros = alturaMetros,
        pesoKg = pesoKg,
        atributos = atributos.joinToString(",") { atributo -> "${atributo.nome}:${atributo.valor}" }
    )

fun PokemonDetalheEntity.toDomain(): PokemonDetalhe =
    PokemonDetalhe(
        id = id,
        nome = nome,
        imagemUrl = imagemUrl,
        tipos = tipos.split(","),
        alturaMetros = alturaMetros,
        pesoKg = pesoKg,
        atributos = atributos.split(",").map { texto ->
            val partes = texto.split(":")
            Atributo(nome = partes[0], valor = partes[1].toInt())
        }
    )

// ---------- Favoritos ----------

fun Pokemon.toFavoritoEntity(): FavoritoEntity =
    FavoritoEntity(id = id, nome = nome, imagemUrl = imagemUrl)

fun FavoritoEntity.toDomain(): Pokemon =
    Pokemon(id = id, nome = nome, imagemUrl = imagemUrl)
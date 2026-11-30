package com.example.pokedexapp.data.remote

import com.google.gson.annotations.SerializedName

data class PokemonListResponse(
    val results: List<NamedResourceDto>
)

data class NamedResourceDto(
    val name: String,
    val url: String
)

data class PokemonDetailDto(
    val id: Int,
    val name: String,
    val height: Int,
    val weight: Int,
    val types: List<TypeslotDto>,
    val stats: List<StatslotDto>
)

data class TypeslotDto(
    val type: NamedResourceDto
)

data class StatslotDto(
    @SerializedName("base_stat") val baseStat: Int,
    val stat: NamedResourceDto
)
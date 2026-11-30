package com.example.pokedexapp.domain.model

data class Pokemon(
    val id: Int,
    val nome: String,
    val imagemUrl: String
)

data class PokemonDetalhe(
    val id: Int,
    val nome: String,
    val imagemUrl: String,
    val tipos: List<String>,
    val alturaMetros: Double,
    val pesoKg: Double,
    val atributos: List<Atributo>
)

data class Atributo(
    val nome: String,
    val valor: Int
)
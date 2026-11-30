package com.example.pokedexapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pokemons")
data class PokemonEntity(
    @PrimaryKey val id: Int,
    val nome: String,
    val imagemUrl: String
)

@Entity(tableName = "detalhes")
data class PokemonDetalheEntity(
    @PrimaryKey val id: Int,
    val nome: String,
    val imagemUrl: String,
    val tipos: String,
    val alturaMetros: Double,
    val pesoKg: Double,
    val atributos: String
)

@Entity(tableName = "favoritos")
data class FavoritoEntity(
    @PrimaryKey val id: Int,
    val nome: String,
    val imagemUrl: String
)
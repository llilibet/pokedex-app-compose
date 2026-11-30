package com.example.pokedexapp.data.local

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface PokemonDao {

    @Query("SELECT * FROM pokemons ORDER BY id")
    fun pagingSource(): PagingSource<Int, PokemonEntity>

    @Query("SELECT COUNT(*) FROM pokemons")
    suspend fun contar(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun inserirTodos(pokemons: List<PokemonEntity>)

    @Query("SELECT * FROM detalhes WHERE LOWER(nome) = LOWER(:nome)")
    suspend fun buscarDetalhe(nome: String): PokemonDetalheEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun inserirDetalhe(detalhe: PokemonDetalheEntity)
}
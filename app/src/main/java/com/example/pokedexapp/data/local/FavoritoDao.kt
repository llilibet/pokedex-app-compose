package com.example.pokedexapp.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoritoDao {

    @Query("SELECT * FROM favoritos ORDER BY id")
    fun listar(): Flow<List<FavoritoEntity>>

    @Query("SELECT EXISTS(SELECT 1 FROM favoritos WHERE LOWER(nome) = LOWER(:nome))")
    fun ehFavorito(nome: String): Flow<Boolean>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun inserir(favorito: FavoritoEntity)

    @Delete
    suspend fun excluir(favorito: FavoritoEntity)
}
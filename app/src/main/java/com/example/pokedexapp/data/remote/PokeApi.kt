package com.example.pokedexapp.data.remote

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface PokeApi {

    @GET("pokemon")
    suspend fun listar(
        @Query("limit") limite: Int,
        @Query("offset") offset: Int
    ): PokemonListResponse

    @GET("pokemon/{nome}")
    suspend fun buscarDetalhe(@Path("nome") nome: String): PokemonDetailDto
}
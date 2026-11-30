package com.example.pokedexapp.data.repository

import androidx.paging.ExperimentalPagingApi
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.map
import com.example.pokedexapp.data.local.FavoritoDao
import com.example.pokedexapp.data.local.PokemonDao
import com.example.pokedexapp.data.mapper.imagemDoPokemon
import com.example.pokedexapp.data.mapper.toDomain
import com.example.pokedexapp.data.mapper.toEntity
import com.example.pokedexapp.data.mapper.toFavoritoEntity
import com.example.pokedexapp.data.paging.PokemonRemoteMediator
import com.example.pokedexapp.data.remote.PokeApi
import com.example.pokedexapp.domain.model.Atributo
import com.example.pokedexapp.domain.model.Pokemon
import com.example.pokedexapp.domain.model.PokemonDetalhe
import com.example.pokedexapp.domain.repository.PokemonRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject

class PokemonRepositoryImpl @Inject constructor(
    private val api: PokeApi,
    private val pokemonDao: PokemonDao,
    private val favoritoDao: FavoritoDao
) : PokemonRepository {

    @OptIn(ExperimentalPagingApi::class)
    override fun listarPaginado(): Flow<PagingData<Pokemon>> =
        Pager(
            config = PagingConfig(pageSize = 20),
            remoteMediator = PokemonRemoteMediator(api, pokemonDao),
            pagingSourceFactory = { pokemonDao.pagingSource() }
        ).flow.map { pagingData ->
            pagingData.map { entity -> entity.toDomain() }
        }

    override suspend fun buscarDetalhe(nome: String): PokemonDetalhe {
        return try {
            val dto = api.buscarDetalhe(nome.lowercase())
            val detalhe = PokemonDetalhe(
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
            pokemonDao.inserirDetalhe(detalhe.toEntity())
            detalhe
        } catch (e: IOException) {
            pokemonDao.buscarDetalhe(nome)?.toDomain() ?: throw e
        }
    }

    override fun listarFavoritos(): Flow<List<Pokemon>> =
        favoritoDao.listar().map { lista -> lista.map { entity -> entity.toDomain() } }

    override fun ehFavorito(nome: String): Flow<Boolean> =
        favoritoDao.ehFavorito(nome)

    override suspend fun favoritar(pokemon: Pokemon) =
        favoritoDao.inserir(pokemon.toFavoritoEntity())

    override suspend fun desfavoritar(pokemon: Pokemon) =
        favoritoDao.excluir(pokemon.toFavoritoEntity())
}
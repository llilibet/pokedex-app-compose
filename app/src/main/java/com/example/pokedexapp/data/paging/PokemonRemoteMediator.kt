package com.example.pokedexapp.data.paging

import androidx.paging.ExperimentalPagingApi
import androidx.paging.LoadType
import androidx.paging.PagingState
import androidx.paging.RemoteMediator
import com.example.pokedexapp.data.local.PokemonDao
import com.example.pokedexapp.data.local.PokemonEntity
import com.example.pokedexapp.data.mapper.toEntity
import com.example.pokedexapp.data.remote.PokeApi

@OptIn(ExperimentalPagingApi::class)
class PokemonRemoteMediator(
    private val api: PokeApi,
    private val dao: PokemonDao
) : RemoteMediator<Int, PokemonEntity>() {

    override suspend fun initialize(): InitializeAction =
        if (dao.contar() > 0) InitializeAction.SKIP_INITIAL_REFRESH
        else InitializeAction.LAUNCH_INITIAL_REFRESH

    override suspend fun load(
        loadType: LoadType,
        state: PagingState<Int, PokemonEntity>
    ): MediatorResult {
        val offset = when (loadType) {
            LoadType.REFRESH -> 0
            LoadType.PREPEND -> return MediatorResult.Success(endOfPaginationReached = true)
            LoadType.APPEND -> dao.contar()
        }

        return try {
            val resposta = api.listar(limite = state.config.pageSize, offset = offset)
            dao.inserirTodos(resposta.results.map { dto -> dto.toEntity() })
            MediatorResult.Success(endOfPaginationReached = resposta.results.isEmpty())
        } catch (e: Exception) {
            MediatorResult.Error(e)
        }
    }
}

package com.example.pokedexapp.presentation.lista

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.itemKey
import coil3.compose.AsyncImage
import com.example.pokedexapp.R
import com.example.pokedexapp.domain.model.Pokemon
import java.io.IOException

@Composable
fun PokemonListScreen(
    onPokemonClick: (String) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: PokemonListViewModel = hiltViewModel()
) {
    val pokemons = viewModel.pokemons.collectAsLazyPagingItems()
    val refresh = pokemons.loadState.refresh

    if (pokemons.itemCount == 0 && refresh is LoadState.Loading) {
        Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
    } else if (pokemons.itemCount == 0 && refresh is LoadState.Error) {
        val mensagem = if (refresh.error is IOException) R.string.erro_conexao else R.string.erro_generico
        Column(
            modifier = modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = stringResource(mensagem))
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = { pokemons.retry() }) {
                Text(text = stringResource(R.string.tentar_novamente))
            }
        }
    } else {
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = modifier.fillMaxSize(),
            contentPadding = PaddingValues(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(
                count = pokemons.itemCount,
                key = pokemons.itemKey { it.id }
            ) { index ->
                val pokemon = pokemons[index]
                if (pokemon != null) {
                    PokemonCard(
                        pokemon = pokemon,
                        onClick = { onPokemonClick(pokemon.nome) }
                    )
                }
            }

            when (pokemons.loadState.append) {
                is LoadState.Loading -> item(span = { GridItemSpan(maxLineSpan) }) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }

                is LoadState.Error -> item(span = { GridItemSpan(maxLineSpan) }) {
                    Button(onClick = { pokemons.retry() }) {
                        Text(text = stringResource(R.string.tentar_novamente))
                    }
                }

                else -> {}
            }
        }
    }
}

@Composable
fun PokemonCard(pokemon: Pokemon, onClick: () -> Unit) {
    Card(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AsyncImage(
                model = pokemon.imagemUrl,
                contentDescription = pokemon.nome,
                modifier = Modifier.size(120.dp)
            )
            Text(
                text = "#${pokemon.id.toString().padStart(3, '0')}",
                style = MaterialTheme.typography.labelMedium
            )
            Text(
                text = pokemon.nome,
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}

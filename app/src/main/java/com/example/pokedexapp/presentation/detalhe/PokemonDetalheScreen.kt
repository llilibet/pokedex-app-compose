package com.example.pokedexapp.presentation.detalhe

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import coil3.compose.AsyncImage
import com.example.pokedexapp.R
import com.example.pokedexapp.domain.model.PokemonDetalhe

@Composable
fun PokemonDetalheScreen(
    onVoltar: () -> Unit,
    viewModel: PokemonDetalheViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val ehFavorito by viewModel.ehFavorito.collectAsState()

    Column(modifier = Modifier.fillMaxSize()) {
        TextButton(onClick = onVoltar) {
            Text(text = stringResource(R.string.voltar))
        }

        when (val state = uiState) {
            is PokemonDetalheUiState.Loading -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }

            is PokemonDetalheUiState.Error -> {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = stringResource(state.mensagem))
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(onClick = { viewModel.carregar() }) {
                        Text(text = stringResource(R.string.tentar_novamente))
                    }
                }
            }

            is PokemonDetalheUiState.Success -> DetalheConteudo(
                detalhe = state.detalhe,
                ehFavorito = ehFavorito,
                onFavoritoClick = { viewModel.onFavoritoClick() }
            )
        }
    }
}

@Composable
fun DetalheConteudo(
    detalhe: PokemonDetalhe,
    ehFavorito: Boolean,
    onFavoritoClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AsyncImage(
            model = detalhe.imagemUrl,
            contentDescription = detalhe.nome,
            modifier = Modifier.size(200.dp)
        )

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "#${detalhe.id.toString().padStart(3, '0')} ${detalhe.nome}",
                style = typography.headlineMedium
            )
            TextButton(onClick = onFavoritoClick) {
                Text(
                    text = if (ehFavorito) "❤️" else "🤍",
                    style = typography.headlineMedium
                )
            }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            detalhe.tipos.forEach { tipo ->
                AssistChip(onClick = { }, label = { Text(tipo) })
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
        Text(text = stringResource(R.string.altura, detalhe.alturaMetros))
        Text(text = stringResource(R.string.peso, detalhe.pesoKg))

        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = stringResource(R.string.atributos),
            style = typography.titleMedium
        )

        detalhe.atributos.forEach { atributo ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = atributo.nome, modifier = Modifier.width(130.dp))
                LinearProgressIndicator(
                    progress = { atributo.valor / 255f },
                    modifier = Modifier.weight(1f)
                )
                Text(text = atributo.valor.toString(), modifier = Modifier.padding(start = 8.dp))
            }
        }
    }
}

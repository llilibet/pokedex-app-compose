package com.example.pokedexapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import com.example.pokedexapp.presentation.lista.PokemonListScreen
import com.example.pokedexapp.ui.theme.PokedexAppTheme
import dagger.hilt.android.AndroidEntryPoint
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.NavType
import com.example.pokedexapp.presentation.detalhe.PokemonDetalheScreen
import com.example.pokedexapp.presentation.favoritos.FavoritosScreen

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PokedexAppTheme {
                val navController = rememberNavController()

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "lista",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable("lista") {
                            Column {
                                TextButton(onClick = { navController.navigate("favoritos") }) {
                                    Text(text = stringResource(R.string.ver_favoritos))
                                }
                                PokemonListScreen(
                                    onPokemonClick = { nome -> navController.navigate("detalhe/$nome") }
                                )
                            }
                        }
                        composable("favoritos") {
                            FavoritosScreen(
                                onPokemonClick = { nome -> navController.navigate("detalhe/$nome") },
                                onVoltar = { navController.popBackStack() }
                            )
                        }
                        composable(
                            route = "detalhe/{nome}",
                            arguments = listOf(navArgument("nome") { type = NavType.StringType })
                        ) {
                            PokemonDetalheScreen(onVoltar = { navController.popBackStack() })
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PokedexAppTheme {
        Greeting("Android")
    }
}
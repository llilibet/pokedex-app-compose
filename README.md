# ⚡ PokedexApp

App de Pokédex feito em Kotlin com Jetpack Compose, consumindo a [PokéAPI](https://pokeapi.co).
Lista os 151 Pokémon da 1ª geração e mostra os detalhes de cada um.

## 📱 Funcionalidades
- Grade com os 151 Pokémon (imagem, número e nome)
- Tela de detalhe com tipos, altura, peso e atributos (barras de progresso)
- Estados de carregamento, erro e "tentar novamente"
- Imagens carregadas da internet com cache (Coil)

## 📸 Prints
| Lista | Detalhe | Erro |
|---|---|---|
| <img src="screenshots/lista.png" width="200"> | <img src="screenshots/detalhe.png" width="200"> | <img src="screenshots/erro.png" width="200"> |

## 🛠️ Tecnologias
- Kotlin + Jetpack Compose (Material 3)
- Retrofit + Gson (consumo da API REST)
- Coil (carregamento de imagens)
- Hilt (injeção de dependência)
- Coroutines + StateFlow
- Navigation Compose (com argumento entre telas)
- Clean Architecture + MVVM

## 🏗️ Arquitetura
O app é dividido em 3 camadas. O **domain** não depende de nenhuma outra:
ele é Kotlin puro, sem Retrofit e sem Android.

```
presentation  →  domain  ←  data
```

```
com.example.pokedexapp
├── domain/                → regras do app (Kotlin puro)
│   ├── model/             (Pokemon, PokemonDetalhe, Atributo)
│   ├── repository/        (interface PokemonRepository: o contrato)
│   └── usecase/           (ListarPokemonsUseCase, BuscarDetalheUseCase)
├── data/                  → de onde vêm os dados
│   ├── remote/            (PokeApi com Retrofit + DTOs no formato do JSON)
│   └── repository/        (PokemonRepositoryImpl: chama a API e converte DTO → modelo)
├── di/                    → Hilt
│   ├── NetworkModule      (@Provides: cria o Retrofit e a PokeApi)
│   └── RepositoryModule   (@Binds: liga a interface à implementação)
├── presentation/          → telas e estado
│   ├── lista/             (PokemonListScreen + ViewModel + UiState)
│   └── detalhe/           (PokemonDetalheScreen + ViewModel + UiState)
├── MainActivity           (NavHost: rotas "lista" e "detalhe/{nome}")
└── PokedexApplication     (@HiltAndroidApp)
```

**Inversão de dependência:**
os Use Cases dependem da **interface** `PokemonRepository` (domain), e não da
implementação com Retrofit (data). O Hilt liga as duas com `@Binds`. Assim, dá para
trocar a fonte de dados sem mexer no domain nem nas telas.

**DTO × modelo:**
os DTOs têm o formato exato do JSON da API. O repository os converte em modelos do
domain, já com o nome capitalizado, o id extraído da URL e a altura/peso em metros e kg.

**Detalhe sem LaunchedEffect:**
o `PokemonDetalheViewModel` lê o nome da rota pelo `SavedStateHandle` (entregue pelo
Hilt) e já carrega os dados no `init`.


# ⚡ PokedexApp

App de Pokédex feito em Kotlin com Jetpack Compose, consumindo a [PokéAPI](https://pokeapi.co).
Lista todos os Pokémon com **carregamento sob demanda**, mostra os detalhes de cada um,
permite **favoritar** e **funciona sem internet** com o que já foi carregado.

## 📱 Funcionalidades
- Grade de Pokémon que **carrega mais ao rolar** (Paging 3)
- Tela de detalhe com tipos, altura, peso e atributos (barras de progresso)
- **Favoritar** e ver a **lista de favoritos**
- **Modo offline**: a lista e os detalhes já abertos ficam salvos no banco local
- Estados de carregamento, erro e "tentar novamente"
- Imagens carregadas da internet com cache (Coil)

## 📸 Prints
| Lista | Detalhe | Favoritos | Offline |
|---|---|---|---|
| <img src="screenshots/lista.png" width="200"> | <img src="screenshots/detalhe.png" width="200"> | <img src="screenshots/favoritos.png" width="200"> | <img src="screenshots/offline.png" width="200"> |

## 🛠️ Tecnologias
- Kotlin + Jetpack Compose (Material 3)
- Retrofit + Gson (consumo da API REST)
- Room (banco de dados local)
- Paging 3 com `RemoteMediator` (paginação + cache offline)
- Coil (carregamento de imagens)
- Hilt (injeção de dependência)
- Coroutines + Flow / StateFlow
- Navigation Compose (com argumento entre telas)
- Clean Architecture + MVVM

## 🏗️ Arquitetura
O app é dividido em 3 camadas. O **domain** não depende das outras: ele define os
modelos, o contrato do repository e os casos de uso.

```
presentation  →  domain  ←  data
```

```
com.example.pokedexapp
├── domain/                → regras do app
│   ├── model/             (Pokemon, PokemonDetalhe, Atributo)
│   ├── repository/        (interface PokemonRepository: o contrato)
│   └── usecase/           (ListarPokemons, BuscarDetalhe, ListarFavoritos,
│                           ObservarFavorito, AlternarFavorito)
├── data/                  → de onde vêm os dados
│   ├── remote/            (PokeApi com Retrofit + DTOs no formato do JSON)
│   ├── local/             (Room: entidades, DAOs e PokedexDatabase)
│   ├── paging/            (PokemonRemoteMediator: API → Room)
│   ├── mapper/            (conversões DTO ↔ Entity ↔ modelo do domain)
│   └── repository/        (PokemonRepositoryImpl)
├── di/                    → Hilt
│   ├── NetworkModule      (@Provides: Retrofit e PokeApi)
│   ├── DatabaseModule     (@Provides: banco Room e DAOs)
│   └── RepositoryModule   (@Binds: liga a interface à implementação)
├── presentation/          → telas e estado
│   ├── lista/             (grade paginada)
│   ├── detalhe/           (detalhe + botão de favoritar)
│   └── favoritos/         (lista de favoritos)
├── MainActivity           (NavHost: "lista", "detalhe/{nome}" e "favoritos")
└── PokedexApplication     (@HiltAndroidApp)
```

### Paginação + offline: o banco como fonte única da verdade
```
API ──► RemoteMediator ──► Room (tabela pokemons) ──► PagingSource ──► Tela
```
- A tela **lê somente do Room**, nunca direto da API.
- Quando a lista chega ao fim do que está salvo, o `RemoteMediator` baixa a próxima
  página (`offset` = quantidade já salva) e a insere no banco. O Room então emite a lista nova.
- Ao abrir o app com dados já salvos, o carregamento inicial é pulado
  (`SKIP_INITIAL_REFRESH`). Por isso, a lista aparece **mesmo sem internet**.

### Detalhe offline
Cada detalhe aberto é salvo na tabela `detalhes`. Se a API falhar por falta de conexão
(`IOException`), o repository devolve a versão salva. Se ela não existir, a tela mostra o erro.

### Favoritos em tabela separada
Os favoritos ficam na tabela `favoritos`, separados do cache da API. Assim, atualizar
o cache (`REPLACE`) **nunca apaga** um favorito. A tela de favoritos e o botão ❤️ observam
o banco com `Flow` e se atualizam sozinhos.

### Inversão de dependência
Os casos de uso dependem da **interface** `PokemonRepository` (domain), e não da
implementação (data). O Hilt liga as duas com `@Binds`.


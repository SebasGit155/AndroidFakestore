# FakeStore

App Android de e-commerce construida con **Clean Architecture**, **Jetpack Compose** y **corrutinas**, consumiendo la API pública de [fakestoreapi.com](https://fakestoreapi.com).

Los favoritos se guardan localmente en Room y están **aislados por usuario**: lo que marca un usuario no aparece en la sesión de otro.

---

## Stack

| Capa | Tecnología |
|---|---|
| UI | Jetpack Compose · Material 3 · Navigation Compose |
| Presentación | ViewModel · StateFlow · `collectAsStateWithLifecycle` |
| Inyección de dependencias | Hilt (Dagger) |
| Red | Retrofit · Gson · OkHttp |
| Persistencia | Room |
| Imágenes | Coil |
| Asincronía | Kotlin Coroutines · Flow |
| Testing | JUnit 5 · MockK 

**Kotlin** 2.0.21 · **AGP** 8.13.2 · **JDK** 17 · `minSdk` 26 · `targetSdk` 36

---

## Arquitectura

Tres capas con dependencias apuntando siempre hacia adentro: la UI conoce al dominio, el dominio no conoce a nadie, y los datos implementan las interfaces que el dominio define.

```
app/src/main/java/com/sebas/fakestore/
│
├── domain/                    ← Núcleo. Sin dependencias de Android.
│   ├── model/                 ProductModel, UserModel
│   ├── repository/            Interfaces (ProductRepository, UserRepository)
│   └── useCase/               GetProducts, GetUser, ToggleFavorite,
│                              ObserveFavoriteProducts
│
├── data/                      ← Implementa las interfaces del dominio.
│   ├── remote/                Retrofit APIs, DTOs y mappers DTO→dominio
│   ├── local/                 Room: AppDatabase, DAO, entidades, mappers
│   ├── dataSource/            Abstracción sobre remoto y local
│   ├── repository/            ProductRepositoryImpl, UserRepositoryImpl
│   └── session/               SessionManager (usuario activo)
│
├── ui/                        ← Compose.
│   ├── screens/               list · detail · favorites · profile
│   │                          (cada una con su View + ViewModel + UiState)
│   ├── components/            StoreHeader, ProductCard, StateMessage,
│   │                          FavoriteButton
│   ├── navigation/            NavGraph, Screen
│   └── theme/                 Tema Nocturne (paleta oscura)
│
├── di/                        ← Módulos de Hilt
└── util/                      ← Resource<T>, ErrorMessages
```

### Flujo de datos

```
Compose  ──observa──▶  StateFlow  ──▶  ViewModel  ──▶  UseCase  ──▶  Repository
                                                                         │
                                                          ┌──────────────┴──────────────┐
                                                          ▼                             ▼
                                                    Retrofit (API)              Room (favoritos)
```

`Resource<T>` (`Success` / `Error` / `Loading`) transporta los errores como dato en lugar de propagar excepciones hasta la UI.

---

## Decisiones de diseño


### Sesión

`SessionManager` es la fuente única del usuario activo. Hoy está fijo en el **usuario 8** para pruebas:

```kotlin
companion object { const val DEFAULT_USER_ID = 8 }
```

Como es un `StateFlow`, cuando exista una pantalla de login basta con llamar a `setCurrentUser(id)`: los favoritos, el contador del perfil y el nombre del header se recalculan solos.

### Errores

Los mensajes viven centralizados en `util/ErrorMessages`. Las lecturas de favoritos no propagan excepciones de Room —emiten lista vacía y publican el motivo en un `SharedFlow` aparte— para que un fallo de base de datos no tumbe el `collect` del ViewModel ni se confunda con "no tienes favoritos".


## Cómo ejecutarlo

```bash
git clone https://github.com/SebasGit155/AndroidFakestore.git
```

O ábrelo en **Android Studio** (Ladybug o superior) y dale a Run. No necesita claves ni configuración: `fakestoreapi.com` es pública y `local.properties` lo genera el IDE solo.


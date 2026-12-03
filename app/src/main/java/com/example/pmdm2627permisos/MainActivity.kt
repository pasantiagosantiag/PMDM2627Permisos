package com.example.pmdm2627permisos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Camera
import androidx.compose.material.icons.filled.CameraFront
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Shop
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import androidx.savedstate.serialization.SavedStateConfiguration
import com.example.pmdm2627permisos.application.AddImagesUseCase
import com.example.pmdm2627permisos.application.GetAllCharacterUseCase
import com.example.pmdm2627permisos.application.GetAllImagesUseCase
import com.example.pmdm2627permisos.application.RemoveImagesUseCase
import com.example.pmdm2627permisos.domain.ImagesRepository
import com.example.pmdm2627permisos.domain.RickyRepository
import com.example.pmdm2627permisos.infraestructure.ImagesRepositoryImp
import com.example.pmdm2627permisos.infraestructure.RestRickyRepository
import com.example.pmdm2627permisos.ui.components.CharacterCard
import com.example.pmdm2627permisos.ui.routes.MainRoutes
import com.example.pmdm2627permisos.ui.theme.PMDM2627PermisosTheme
import com.example.pmdm2627permisos.ui.viewmodels.GaleriaScreen
import com.example.pmdm2627permisos.ui.viewmodels.GaleriaViewModel
import com.example.pmdm2627permisos.ui.viewmodels.HomeScreen
import com.example.pmdm2627permisos.ui.viewmodels.RickyViewModel
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic

data  class AppDestination(val label: String, val icon: ImageVector, val action: ( () -> Unit), val route: MainRoutes) {

}

private val navConfig = SavedStateConfiguration {
    serializersModule = SerializersModule {
        polymorphic(NavKey::class) {
            // Registra todas las pantallas/rutas de tu sealed interface
            subclass(MainRoutes.Ricky::class, MainRoutes.Ricky.serializer())
            subclass(MainRoutes.Home::class, MainRoutes.Home.serializer())
            subclass(MainRoutes.Camera1::class, MainRoutes.Camera1.serializer())
            subclass(MainRoutes.Camera2::class, MainRoutes.Camera2.serializer())

        }
    }
}


class MainActivity : ComponentActivity() {
    val repository: RickyRepository= RestRickyRepository()
    //se le pasa el contexto
    val imageRepository: ImagesRepository by lazy {
        ImagesRepositoryImp(applicationContext)
    }
//val imageRepository: ImagesRepository= ImagesRepositoryImp(applicationContext)
   override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel = remember {
                RickyViewModel(
                    getAllUseCase = GetAllCharacterUseCase(repository)
                )
            }
            val galeriaViewModel = remember {
                GaleriaViewModel(
                    getAllImagesUseCase = GetAllImagesUseCase(imageRepository),
                    addImagesUseCase = AddImagesUseCase(imageRepository),
                    removeImagesUseCase = RemoveImagesUseCase(imageRepository),
                )
            }

            val searchQuery by viewModel.searchFilter.collectAsState()
            val items= viewModel.items.collectAsState(initial = emptyList())

            PMDM2627PermisosTheme {
                val backStack = rememberNavBackStack(navConfig, MainRoutes.Home)
                val appDestinations=listOf<AppDestination>(
                    AppDestination(
                        "HOME",
                        Icons.Default.Home,
                        action = {  backStack.removeLastOrNull()
                            backStack.add(MainRoutes.Home)},
                        MainRoutes.Home

                    ),
                    AppDestination(
                        "Personajes",
                        Icons.Default.Person,
                        action = {  backStack.removeLastOrNull()
                            backStack.add(MainRoutes.Ricky)},
                        MainRoutes.Ricky
                    ),
                    AppDestination(
                        "Camera1",
                        Icons.Default.Camera,
                        action = {  backStack.removeLastOrNull()
                            backStack.add(MainRoutes.Camera1)
                        },
                        MainRoutes.Camera1
                    ),
                    AppDestination(
                        "Camera2",
                        Icons.Default.CameraFront,
                        action = {  backStack.removeLastOrNull()
                            backStack.add(MainRoutes.Camera2)
                        },
                        MainRoutes.Camera2
                    )

                )
                NavigationSuiteScaffold(
                    navigationSuiteItems = {
                        appDestinations.forEach { dest ->

                            item(
                                icon = {
                                        Icon(
                                            imageVector = dest.icon,
                                            contentDescription = dest.label
                                        )

                                },
                                label = { Text(dest.label) },
                                selected = backStack.lastOrNull() == dest.route,
                                onClick = { dest.action() }
                            )
                        }
                    }
                ) {
                    // Contenido de cada pantalla
                    NavDisplay(
                        backStack = backStack,
                        onBack = { backStack.removeLastOrNull() },
                        entryProvider = { key ->
                            when (key) {
                                is MainRoutes.Home -> NavEntry(key) {

                                    HomeScreen()
                                }

                                is MainRoutes.Ricky -> NavEntry(key) {
                                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                        LazyVerticalGrid(
                                            columns = GridCells.Adaptive(minSize = 140.dp),
                                            contentPadding = PaddingValues(16.dp),
                                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                                            verticalArrangement = Arrangement.spacedBy(12.dp)
                                        ) {
                                            item(span = { GridItemSpan(maxLineSpan) }) {
                                                Text("Personajes")
                                            }
                                            item( span = { GridItemSpan(maxLineSpan) }) {
                                                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {

                                                    // Cuadro de búsqueda
                                                    OutlinedTextField(
                                                        value = searchQuery,
                                                        onValueChange = {

                                                            viewModel.onSearchQueryChanged(it)
                                                        }, // Se comunica hacia arriba
                                                        modifier = Modifier
                                                            .fillMaxWidth()
                                                            .padding(8.dp).weight(1f),
                                                        //placeholder = { "${placeOrder}" },
                                                        leadingIcon = {
                                                            Icon(imageVector = Icons.Default.Search, contentDescription = "Buscar")
                                                        },
                                                        singleLine = true
                                                    )

                                                }

                                            }
                                            items(items.value.size, key = { it }) { index ->
                                                CharacterCard(
                                                    item = items.value.get(index),
                                                )
                                            }
                                        }

                                    }
                                }
                                is MainRoutes.Camera1 -> NavEntry(key) {
                                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
                                        GaleriaScreen(galeriaViewModel)
                                    }
                                }
                                is MainRoutes.Camera2 -> NavEntry(key) {
                                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {

                                    }
                                }


                                else -> {
                                    error("Unknown route: $key")
                                }
                            }
                        })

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
    PMDM2627PermisosTheme {
        Greeting("Android")
    }
}
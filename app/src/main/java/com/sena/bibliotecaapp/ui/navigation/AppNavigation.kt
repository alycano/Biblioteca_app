package com.sena.bibliotecaapp.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel // Importante para usar viewModel()
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.sena.bibliotecaapp.ui.screens.*
import com.sena.bibliotecaapp.viewmodel.BibliotecaViewModel // Tu nueva carpeta

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    // Creamos la instancia del ViewModel aquí
    val viewModel: BibliotecaViewModel = viewModel()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mi Biblioteca SENA") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { navController.navigate("agregar") }) {
                Text("+")
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "inicio",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("inicio") {
                InicioScreen(onNavegarALista = { navController.navigate("lista") })
            }

            composable("lista") {
                // Pasamos la lista del ViewModel a la pantalla
                ListaLibrosScreen(
                    libros = viewModel.libros,
                    onVolver = { navController.popBackStack() },
                    onNavegarADetalle = { titulo -> navController.navigate("detalle/$titulo") }
                )
            }

            composable(
                route = "detalle/{tituloLibro}",
                arguments = listOf(navArgument("tituloLibro") { type = NavType.StringType })
            ) { backStackEntry ->
                DetalleLibroScreen(
                    tituloLibro = backStackEntry.arguments?.getString("tituloLibro"),
                    onVolver = { navController.popBackStack() }
                )
            }

            composable("agregar") {
                AgregarLibroScreen(
                    onGuardar = { titulo ->
                        // Aquí llamamos a la función del ViewModel
                        viewModel.agregarLibro(titulo, "Autor Pendiente", "2026")
                        navController.popBackStack()
                    },
                    onVolver = { navController.popBackStack() }
                )
            }
        }
    }
}
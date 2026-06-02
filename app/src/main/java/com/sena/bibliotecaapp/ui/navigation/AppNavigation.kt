package com.sena.bibliotecaapp.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.sena.bibliotecaapp.ui.screens.*
import com.sena.bibliotecaapp.viewmodel.BibliotecaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val viewModel: BibliotecaViewModel = viewModel() // Instancia única del ViewModel

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mi Biblioteca SENA") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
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
                ListaLibrosScreen(
                    libros = viewModel.libros,
                    onVolver = { navController.popBackStack() },
                    onNavegarADetalle = { libro ->
                        navController.navigate("detalle/${libro.titulo}/${libro.fechaReserva}/${libro.codigoReserva}")
                    },
                    onEliminar = { libro -> viewModel.eliminarLibro(libro) },
                    onNavegarACrear = { navController.navigate("crear") }
                )
            }

            composable("crear") {
                CrearReservaScreen(viewModel = viewModel, onVolver = { navController.popBackStack() })
            }

            composable(
                route = "detalle/{titulo}/{fecha}/{codigo}",
                arguments = listOf(
                    navArgument("titulo") { type = NavType.StringType },
                    navArgument("fecha") { type = NavType.StringType },
                    navArgument("codigo") { type = NavType.StringType }
                )
            ) { backStackEntry ->
                DetalleLibroScreen(
                    titulo = backStackEntry.arguments?.getString("titulo"),
                    fecha = backStackEntry.arguments?.getString("fecha"),
                    codigo = backStackEntry.arguments?.getString("codigo"),
                    onRenovar = { titulo, fecha -> navController.navigate("renovar/$titulo/$fecha") },
                    onVolver = { navController.popBackStack() }
                )
            }

            // CORRECCIÓN AQUÍ: Pasamos el viewModel a la pantalla de Renovar
            composable(
                route = "renovar/{titulo}/{fecha}",
                arguments = listOf(
                    navArgument("titulo") { type = NavType.StringType },
                    navArgument("fecha") { type = NavType.StringType }
                )
            ) { backStackEntry ->
                RenovarReservaScreen(
                    titulo = backStackEntry.arguments?.getString("titulo"),
                    fechaOriginal = backStackEntry.arguments?.getString("fecha"),
                    onConfirmar = { navController.navigate("confirmacion") },
                    onVolver = { navController.popBackStack() },
                    viewModel = viewModel // <--- ¡Esto es lo que faltaba!
                )
            }

            composable("confirmacion") {
                ConfirmacionScreen(
                    onVolverAlInicio = { navController.navigate("lista") { popUpTo("lista") { inclusive = true } } }
                )
            }
        }
    }
}
package com.sena.bibliotecaapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DetalleLibroScreen(tituloLibro: String?, onVolver: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Button(onClick = onVolver) { Text("Volver a la lista") }
        Spacer(modifier = Modifier.height(24.dp))
        Text(text = "Información del Libro", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "Título seleccionado: $tituloLibro", style = MaterialTheme.typography.bodyLarge)
    }
}
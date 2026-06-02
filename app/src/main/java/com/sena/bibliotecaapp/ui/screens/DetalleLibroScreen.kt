package com.sena.bibliotecaapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DetalleLibroScreen(
    titulo: String?,
    fecha: String?,
    codigo: String?,
    onRenovar: (String, String) -> Unit, // Recibe titulo y fecha
    onVolver: () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Button(onClick = onVolver) { Text("Volver a la lista") }
        Spacer(modifier = Modifier.height(24.dp))

        Text(text = "Detalle de Reserva", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Libro: ${titulo ?: "N/A"}")
        Text(text = "Fecha: ${fecha ?: "N/A"}")
        Text(text = "Código: ${codigo ?: "N/A"}")

        Spacer(modifier = Modifier.height(24.dp))

        // Botón para ir a renovar
        Button(
            onClick = { onRenovar(titulo ?: "", fecha ?: "") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Renovar Reserva")
        }
    }
}
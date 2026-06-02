package com.sena.bibliotecaapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sena.bibliotecaapp.viewmodel.BibliotecaViewModel

@Composable
fun RenovarReservaScreen(
    titulo: String?,
    fechaOriginal: String?,
    onConfirmar: () -> Unit,
    onVolver: () -> Unit,
    // CORRECCIÓN: Quitamos '= viewModel()' de aquí
    viewModel: BibliotecaViewModel
) {
    var nuevaFecha by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Button(onClick = onVolver) { Text("Volver") }
        Spacer(modifier = Modifier.height(24.dp))

        Text(text = "Renovar Reserva", style = MaterialTheme.typography.headlineMedium)
        Text(text = "Libro: ${titulo ?: "N/A"}")
        Text(text = "Fecha Actual: ${fechaOriginal ?: "N/A"}")

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = nuevaFecha,
            onValueChange = { nuevaFecha = it },
            label = { Text("Nueva Fecha (DD/MM/AAAA)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                if (titulo != null && nuevaFecha.isNotEmpty()) {
                    viewModel.renovarReserva(titulo, nuevaFecha)
                    onConfirmar()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Confirmar Renovación")
        }
    }
}
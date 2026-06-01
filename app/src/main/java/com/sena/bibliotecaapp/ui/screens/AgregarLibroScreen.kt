package com.sena.bibliotecaapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun AgregarLibroScreen(onGuardar: (String) -> Unit, onVolver: () -> Unit) {
    var titulo by remember { mutableStateOf("") }
    var isError by remember { mutableStateOf(false) } // Estado para controlar el error

    Column(modifier = Modifier.padding(16.dp)) {
        OutlinedTextField(
            value = titulo,
            onValueChange = {
                titulo = it
                isError = false // Quitamos el error al escribir
            },
            label = { Text("Nombre del libro") },
            isError = isError, // Se pone rojo si isError es true
            modifier = Modifier.fillMaxWidth()
        )

        // Mensaje de error si el campo está vacío
        if (isError) {
            Text("El título no puede estar vacío", color = Color.Red, style = MaterialTheme.typography.bodySmall)
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            if (titulo.isNotBlank()) {
                onGuardar(titulo)
            } else {
                isError = true // Activamos el error si está vacío
            }
        }) {
            Text("Guardar Libro")
        }
    }
}
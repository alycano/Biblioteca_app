package com.sena.bibliotecaapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ConfirmacionScreen(onVolverAlInicio: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(text = "Renovación Exitosa", style = MaterialTheme.typography.headlineMedium)
        Button(onClick = onVolverAlInicio) {
            Text("Volver a mis reservas")
        }
    }
}
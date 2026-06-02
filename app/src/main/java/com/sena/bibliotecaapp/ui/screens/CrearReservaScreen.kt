package com.sena.bibliotecaapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sena.bibliotecaapp.viewmodel.BibliotecaViewModel

@Composable
fun CrearReservaScreen(viewModel: BibliotecaViewModel, onVolver: () -> Unit) {
    var titulo by remember { mutableStateOf("") }
    var autor by remember { mutableStateOf("") }
    var anio by remember { mutableStateOf("2026") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Nueva Reserva", style = MaterialTheme.typography.headlineMedium)
        OutlinedTextField(value = titulo, onValueChange = { titulo = it }, label = { Text("Título") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = autor, onValueChange = { autor = it }, label = { Text("Autor") }, modifier = Modifier.fillMaxWidth())

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            viewModel.agregarLibro(titulo, autor, anio)
            onVolver()
        }, modifier = Modifier.fillMaxWidth()) {
            Text("Confirmar Reserva")
        }
    }
}

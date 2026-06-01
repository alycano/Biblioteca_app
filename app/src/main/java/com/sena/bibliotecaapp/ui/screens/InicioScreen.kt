package com.sena.bibliotecaapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
// CORRECCIÓN: Cambiamos 'com.example' por 'com.sena'
import com.sena.bibliotecaapp.ui.sections.inicio.BienvenidaSection

@Composable
fun InicioScreen(onNavegarALista: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        // Ahora al ser el mismo paquete, esto funcionará
        BienvenidaSection()

        Button(
            onClick = { onNavegarALista() },
            modifier = Modifier.padding(16.dp)
        ) {
            Text("Ver lista de libros")
        }
    }
}
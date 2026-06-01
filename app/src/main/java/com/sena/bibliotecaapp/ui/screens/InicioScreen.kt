package com.sena.bibliotecaapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.bibliotecaapp.ui.sections.inicio.BienvenidaSection
import androidx.compose.ui.unit.dp

@Composable
fun InicioScreen(onNavegarALista: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        // Llamamos a la sección organizada
        BienvenidaSection()

        Button(
            onClick = { onNavegarALista() },
            modifier = Modifier.padding(16.dp)
        ) {
            Text("Ver lista de libros")
        }
    }
}
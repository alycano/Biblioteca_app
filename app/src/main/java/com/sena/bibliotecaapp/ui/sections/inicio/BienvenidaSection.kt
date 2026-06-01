package com.example.bibliotecaapp.ui.sections.inicio

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bibliotecaapp.ui.theme.MoradoPrincipal

@Composable
fun BienvenidaSection() {
    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Bienvenido a mi Biblioteca",
            color = MoradoPrincipal,
            fontSize = 24.sp
        )
        Text(text = "Explora nuestros libros disponibles")
    }
}

package com.sena.bibliotecaapp.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.sena.bibliotecaapp.model.Libro

@Composable
fun ListaLibrosScreen(
    libros: List<Libro>,
    onVolver: () -> Unit,
    onNavegarADetalle: (String) -> Unit,
    onEliminar: (Libro) -> Unit // <--- NUEVO PARÁMETRO
) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Button(onClick = onVolver) { Text("Volver") }
        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(libros) { libro ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp).fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Columna de información del libro
                        Column(modifier = Modifier.weight(1f).clickable { onNavegarADetalle(libro.titulo) }) {
                            Text(text = libro.titulo, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                            Text(text = "Autor: ${libro.autor}", style = MaterialTheme.typography.bodyMedium)
                        }

                        // Botón de eliminar
                        IconButton(onClick = { onEliminar(libro) }) {
                            Icon(Icons.Default.Delete, contentDescription = "Eliminar libro")
                        }
                    }
                }
            }
        }
    }
}
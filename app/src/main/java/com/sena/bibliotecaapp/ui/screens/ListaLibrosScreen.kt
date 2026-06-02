package com.sena.bibliotecaapp.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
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
    onNavegarADetalle: (Libro) -> Unit,
    onEliminar: (Libro) -> Unit,
    // NUEVO: Parámetro para navegar al formulario
    onNavegarACrear: () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(onClick = onVolver) { Text("Volver") }

            // BOTÓN CORREGIDO: Ahora permite agregar una reserva nueva
            FloatingActionButton(onClick = onNavegarACrear) {
                Icon(Icons.Default.Add, contentDescription = "Nueva Reserva")
            }
        }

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
                        Column(modifier = Modifier.weight(1f).clickable { onNavegarADetalle(libro) }) {
                            Text(text = libro.titulo, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                            Text(text = "Autor: ${libro.autor}", style = MaterialTheme.typography.bodyMedium)
                            Text(text = "Fecha: ${libro.fechaReserva}", style = MaterialTheme.typography.bodySmall)
                        }

                        IconButton(onClick = { onEliminar(libro) }) {
                            Icon(Icons.Default.Delete, contentDescription = "Eliminar libro")
                        }
                    }
                }
            }
        }
    }
}
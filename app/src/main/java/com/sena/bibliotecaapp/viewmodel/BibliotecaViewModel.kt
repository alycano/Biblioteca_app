package com.sena.bibliotecaapp.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.sena.bibliotecaapp.model.Libro

class BibliotecaViewModel : ViewModel() {
    private val _libros = mutableStateListOf(
        // He añadido valores de ejemplo para que las pantallas funcionen desde el inicio
        Libro("Clean Code", "Robert C. Martin", "2008", "15/06/2026", "RES-2026-001"),
        Libro("Don Quijote", "Miguel de Cervantes", "1605", "20/06/2026", "RES-2026-002")
    )

    val libros: List<Libro> get() = _libros

    fun agregarLibro(titulo: String, autor: String, anio: String) {
        _libros.add(Libro(titulo, autor, anio))
    }

    fun eliminarLibro(libro: Libro) {
        _libros.remove(libro)
    }

    // NUEVA FUNCIÓN PARA RENOVAR
    fun renovarReserva(titulo: String, nuevaFecha: String) {
        val index = _libros.indexOfFirst { it.titulo == titulo }
        if (index != -1) {
            val libroActual = _libros[index]
            // Creamos un nuevo objeto con la nueva fecha y el resto de datos igual
            _libros[index] = libroActual.copy(fechaReserva = nuevaFecha)
        }
    }
}

package com.sena.bibliotecaapp.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.sena.bibliotecaapp.model.Libro

class BibliotecaViewModel : ViewModel() {
    private val _libros = mutableStateListOf(
        Libro("Don Quijote", "Miguel de Cervantes", "1605"),
        Libro("Cien Años de Sol", "G. García Márquez", "1967")
    )

    val libros: List<Libro> get() = _libros

    fun agregarLibro(titulo: String, autor: String, anio: String) {
        _libros.add(Libro(titulo, autor, anio))
    }

    // AÑADE ESTA FUNCIÓN:
    fun eliminarLibro(libro: Libro) {
        _libros.remove(libro)
    }
}
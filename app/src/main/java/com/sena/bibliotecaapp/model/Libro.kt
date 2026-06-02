package com.sena.bibliotecaapp.model

data class Libro(
    val titulo: String,
    val autor: String,
    val anio: String,
    // Valores necesarios para el diagrama
    val fechaReserva: String = "15/06/2026",
    val codigoReserva: String = "RES-2026-001"
)
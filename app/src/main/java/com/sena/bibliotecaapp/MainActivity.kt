package com.sena.bibliotecaapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.sena.bibliotecaapp.ui.theme.BibliotecaAppTheme
import com.sena.bibliotecaapp.ui.navigation.AppNavigation // <--- Importamos tu navegación

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BibliotecaAppTheme {
                // Aquí llamamos directamente a tu sistema de navegación.
                // Ya no necesitamos el Scaffold de "Hello Android"
                AppNavigation()
            }
        }
    }
}
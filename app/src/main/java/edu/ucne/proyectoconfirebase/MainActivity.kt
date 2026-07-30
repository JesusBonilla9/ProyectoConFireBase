package edu.ucne.proyectoconfirebase

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import dagger.hilt.android.AndroidEntryPoint
import edu.ucne.proyectoconfirebase.presentation.AuthScreen
import edu.ucne.proyectoconfirebase.ui.theme.ProyectoConFireBaseTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProyectoConFireBaseTheme {
                AuthScreen()
            }
        }
    }
}

package edu.ucne.proyectoconfirebase.presentation

import android.content.Context

sealed class AuthIntent {
    data class SignInWithGoogle(val context: Context) : AuthIntent()
    object SignOut : AuthIntent()
}

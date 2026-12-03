package com.lucfermar.ra2.up6.practica1

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel

class PerfilViewModel(private val savedStateHandle: SavedStateHandle) : ViewModel() {

    var nombre by mutableStateOf(savedStateHandle.get<String>("nombre") ?: "")
        private set
    var apellido by mutableStateOf(savedStateHandle.get<String>("apellido") ?: "")
        private set
    var email by mutableStateOf(savedStateHandle.get<String>("email") ?: "")
        private set
    var telefono by mutableStateOf(savedStateHandle.get<String>("telefono") ?: "")
        private set

    fun actualizarNombre(valor: String) {
        nombre = valor
        savedStateHandle["nombre"] = valor
    }

    fun actualizarApellido(valor: String) {
        apellido = valor
        savedStateHandle["apellido"] = valor
    }

    fun actualizarEmail(valor: String) {
        email = valor
        savedStateHandle["email"] = valor
    }

    fun actualizarTelefono(valor: String) {
        telefono = valor
        savedStateHandle["telefono"] = valor
    }
}
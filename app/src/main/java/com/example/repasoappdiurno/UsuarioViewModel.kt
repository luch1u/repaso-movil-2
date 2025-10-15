package com.example.repasoappdiurno

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class UsuarioViewModel: ViewModel() {

    val estado = MutableStateFlow(UsuarioUiState())

    fun onNombreChange(nombre: String) {
        estado.value = estado.value.copy(nombre = nombre)
    }

    fun onCorreoChange(correo: String) {
        estado.value = estado.value.copy(correo = correo)
    }

    fun onClaveChange(clave: String) {
        estado.value = estado.value.copy(clave = clave)
    }

    fun onAceptaTerminosChange(aceptaTerminos: Boolean) {
        estado.value = estado.value.copy(aceptaTerminos = aceptaTerminos)
    }

    fun validarFormulario(): Boolean {
        val estadoActual = estado.value

        if (estadoActual.nombre.isBlank() ||
            estadoActual.correo.isBlank() ||
            !estadoActual.correo.contains("@") ||
            !estadoActual.correo.contains(".")
            ) {
            return false
        } else {
            return true
        }

    }


}
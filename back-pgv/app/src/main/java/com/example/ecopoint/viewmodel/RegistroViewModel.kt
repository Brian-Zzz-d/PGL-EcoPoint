package com.example.ecopoint.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ecopoint.data.model.RegistroRequest
import com.example.ecopoint.data.repository.Resultado
import com.example.ecopoint.data.repository.UsuarioRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class RegistroEstado {
    object Inactivo : RegistroEstado()
    object Cargando : RegistroEstado()
    object Registrado : RegistroEstado()
    data class Fallo(val mensaje: String) : RegistroEstado()
}

class RegistroViewModel(
    private val repo: UsuarioRepository = UsuarioRepository()
) : ViewModel() {

    private val _estado = MutableStateFlow<RegistroEstado>(RegistroEstado.Inactivo)
    val estado: StateFlow<RegistroEstado> = _estado

    fun registrar(nombre: String, correo: String, cp: String, contrasena: String) {
        viewModelScope.launch {
            _estado.value = RegistroEstado.Cargando
            val peticion = RegistroRequest(nombre, correo, cp, contrasena)
            _estado.value = when (val r = repo.registrar(peticion)) {
                is Resultado.Exito -> RegistroEstado.Registrado
                is Resultado.Error -> RegistroEstado.Fallo(r.mensaje)
            }
        }
    }

    fun reiniciar() {
        _estado.value = RegistroEstado.Inactivo
    }
}
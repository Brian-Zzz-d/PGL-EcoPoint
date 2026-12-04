package com.example.ecopoint.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ecopoint.data.model.SesionUsuario
import com.example.ecopoint.data.repository.Resultado
import com.example.ecopoint.data.repository.UsuarioRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class LoginEstado {
    object Inactivo : LoginEstado()
    object Cargando : LoginEstado()
    data class Exito(val sesion: SesionUsuario) : LoginEstado()
    data class Fallo(val mensaje: String) : LoginEstado()
}

class LoginViewModel(
    private val repo: UsuarioRepository = UsuarioRepository()
) : ViewModel() {

    private val _estado = MutableStateFlow<LoginEstado>(LoginEstado.Inactivo)
    val estado: StateFlow<LoginEstado> = _estado

    fun login(correo: String, contrasena: String) {
        viewModelScope.launch {
            _estado.value = LoginEstado.Cargando
            _estado.value = when (val r = repo.iniciarSesion(correo, contrasena)) {
                is Resultado.Exito -> LoginEstado.Exito(r.datos)
                is Resultado.Error -> LoginEstado.Fallo(r.mensaje)
            }
        }
    }

    fun reiniciar() {
        _estado.value = LoginEstado.Inactivo
    }
}
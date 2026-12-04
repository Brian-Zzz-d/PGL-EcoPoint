package com.example.ecopoint.data.local

import android.content.Context
import com.example.ecopoint.data.model.Usuario

class SesionManager(context: Context) {

    private val prefs = context.getSharedPreferences("sesion", Context.MODE_PRIVATE)

    fun guardar(token: String, usuario: Usuario) {
        prefs.edit()
            .putString("token", token)
            .putInt("id", usuario.idUsuario)
            .putString("nombre", usuario.nombre)
            .putString("correo", usuario.correo)
            .putString("cp", usuario.cp)
            .apply()
    }

    fun haySesion(): Boolean = prefs.getString("token", null) != null

    fun idUsuario(): Int = prefs.getInt("id", -1)

    fun cerrar() {
        prefs.edit().clear().apply()
    }
}
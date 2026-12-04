package com.example.ecopoint.util

import android.util.Patterns

object Validaciones {

    fun nombre(v: String): String? =
        if (v.isBlank()) "El nombre no puede estar vacío" else null

    fun correo(v: String): String? = when {
        v.isBlank() -> "El correo no puede estar vacío"
        !Patterns.EMAIL_ADDRESS.matcher(v).matches() -> "El formato del correo no es válido"
        else -> null
    }

    fun cp(v: String): String? =
        if (v.isBlank()) "El código postal no puede estar vacío" else null

    fun contrasena(v: String): String? = when {
        v.isBlank() -> "La contraseña no puede estar vacía"
        v.length < 8 -> "La contraseña debe tener al menos 8 caracteres"
        else -> null
    }
}
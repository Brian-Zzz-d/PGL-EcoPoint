package com.example.ecopoint.data.model

// Lo que devuelve GET /api/usuarios (la contraseña nunca viaja de vuelta)
data class Usuario(
    val idUsuario: Int,
    val nombre: String,
    val correo: String,
    val cp: String
)

// POST /api/usuarios
data class RegistroRequest(
    val nombre: String,
    val correo: String,
    val cp: String,
    val contrasena: String
)

// PUT /api/usuarios/{id}: tu back solo actualiza nombre y cp
data class UsuarioUpdate(
    val nombre: String,
    val cp: String
)

// POST /api/usuarios/login
data class LoginRequest(
    val correo: String,
    val contrasena: String
)

// El login de tu back devuelve el usuario SIN id
data class UsuarioLogin(
    val nombre: String,
    val correo: String,
    val cp: String
)

data class LoginResponse(
    val token: String,
    val user: UsuarioLogin
)

// Resultado final del inicio de sesión: token + usuario completo con id
data class SesionUsuario(
    val token: String,
    val usuario: Usuario
)

// GET /api/usuarios/existe?correo=...
data class ExisteResponse(
    val exists: Boolean
)

// Todos los errores del back vienen como {"message": "..."}
data class ErrorResponse(
    val message: String
)
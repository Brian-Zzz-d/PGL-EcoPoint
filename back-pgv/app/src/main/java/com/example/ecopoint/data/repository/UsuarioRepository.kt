package com.example.ecopoint.data.repository

import com.example.ecopoint.data.model.*
import com.example.ecopoint.data.network.RetrofitClient
import com.example.ecopoint.data.network.UsuarioApi
import com.google.gson.Gson
import retrofit2.Response
import java.io.IOException

class UsuarioRepository(
    private val api: UsuarioApi = RetrofitClient.usuarioApi
) {

    suspend fun registrar(req: RegistroRequest) = llamar { api.registrar(req) }

    suspend fun login(req: LoginRequest) = llamar { api.login(req) }

    suspend fun obtener(id: Int) = llamar { api.obtener(id) }

    suspend fun actualizar(id: Int, req: UsuarioUpdate) = llamar { api.actualizar(id, req) }

    suspend fun eliminar(id: Int) = llamar { api.eliminar(id) }

    suspend fun existeCorreo(correo: String) = llamar { api.existe(correo) }

    // Login + búsqueda del id (el login de tu back no lo devuelve)
    suspend fun iniciarSesion(correo: String, contrasena: String): Resultado<SesionUsuario> {
        val respuestaLogin = login(LoginRequest(correo, contrasena))
        if (respuestaLogin is Resultado.Error) return Resultado.Error(respuestaLogin.mensaje)
        val datosLogin = (respuestaLogin as Resultado.Exito).datos

        val respuestaLista = llamar { api.listar() }
        if (respuestaLista is Resultado.Error) return Resultado.Error(respuestaLista.mensaje)
        val usuarios = (respuestaLista as Resultado.Exito).datos

        val usuario = usuarios.firstOrNull {
            it.correo.equals(datosLogin.user.correo, ignoreCase = true)
        } ?: return Resultado.Error("No se pudo recuperar tu usuario.")

        return Resultado.Exito(SesionUsuario(datosLogin.token, usuario))
    }

    // Ejecuta la llamada y convierte cualquier fallo en un mensaje legible
    private suspend fun <T> llamar(peticion: suspend () -> Response<T>): Resultado<T> {
        return try {
            val respuesta = peticion()
            val cuerpo = respuesta.body()
            if (respuesta.isSuccessful && cuerpo != null) {
                Resultado.Exito(cuerpo)
            } else {
                Resultado.Error(mensajeDeError(respuesta))
            }
        } catch (e: IOException) {
            Resultado.Error("No se pudo conectar con el servidor. Revisa tu conexión.")
        } catch (e: Exception) {
            Resultado.Error("Ha ocurrido un error inesperado.")
        }
    }

    // Tu back devuelve los errores como {"message": "..."}
    private fun mensajeDeError(respuesta: Response<*>): String {
        val delServidor = try {
            Gson().fromJson(respuesta.errorBody()?.string(), ErrorResponse::class.java)?.message
        } catch (e: Exception) {
            null
        }
        return delServidor ?: when (respuesta.code()) {
            404 -> "No se ha encontrado el recurso."
            else -> "Error del servidor (${respuesta.code()})."
        }
    }
}
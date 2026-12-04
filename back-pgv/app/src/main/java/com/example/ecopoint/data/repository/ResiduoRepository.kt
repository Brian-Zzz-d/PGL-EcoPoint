package com.example.ecopoint.data.repository

import com.example.ecopoint.data.model.Residuo
import com.example.ecopoint.data.network.ResiduoApi
import com.example.ecopoint.data.network.RetrofitClient
import retrofit2.HttpException
import java.io.IOException

class ResiduoRepository {

    private val api: ResiduoApi = RetrofitClient.retrofit.create(ResiduoApi::class.java)

    private suspend fun <T> llamar(bloque: suspend () -> T): Result<T> = try {
        Result.success(bloque())
    } catch (e: IOException) {
        Result.failure(Exception("Sin conexión con el servidor: ${e.message}"))
    } catch (e: HttpException) {
        Result.failure(
            Exception(
                when (e.code()) {
                    400 -> "Datos incorrectos"
                    404 -> "El residuo no existe"
                    else -> "Error del servidor (${e.code()})"
                }
            )
        )
    } catch (e: Exception) {
        Result.failure(Exception("Error: ${e.message}"))
    }

    suspend fun listar() = llamar { api.listar() }
    suspend fun crear(r: Residuo) = llamar { api.crear(r) }
    suspend fun actualizar(id: Int, r: Residuo) = llamar { api.actualizar(id, r) }
    suspend fun borrar(id: Int) = llamar { api.borrar(id) }
}
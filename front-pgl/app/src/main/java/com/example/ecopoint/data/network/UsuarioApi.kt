package com.example.ecopoint.data.network

import com.example.ecopoint.data.model.*
import retrofit2.Response
import retrofit2.http.*

interface UsuarioApi {

    @GET("api/usuarios")
    suspend fun listar(): Response<List<Usuario>>

    @POST("api/usuarios")
    suspend fun registrar(@Body body: RegistroRequest): Response<Usuario>

    @POST("api/usuarios/login")
    suspend fun login(@Body body: LoginRequest): Response<LoginResponse>

    @GET("api/usuarios/{id}")
    suspend fun obtener(@Path("id") id: Int): Response<Usuario>

    @PUT("api/usuarios/{id}")
    suspend fun actualizar(@Path("id") id: Int, @Body body: UsuarioUpdate): Response<Usuario>

    @DELETE("api/usuarios/{id}")
    suspend fun eliminar(@Path("id") id: Int): Response<Unit>

    @GET("api/usuarios/existe")
    suspend fun existe(@Query("correo") correo: String): Response<ExisteResponse>
}
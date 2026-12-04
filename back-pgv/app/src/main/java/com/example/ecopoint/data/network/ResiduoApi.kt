package com.example.ecopoint.data.network

import com.example.ecopoint.data.model.Residuo
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ResiduoApi {
    @GET("api/residuos")
    suspend fun listar(): List<Residuo>

    @POST("api/residuos")
    suspend fun crear(@Body residuo: Residuo): Residuo

    @PUT("api/residuos/{id}")
    suspend fun actualizar(@Path("id") id: Int, @Body residuo: Residuo): Residuo

    @DELETE("api/residuos/{id}")
    suspend fun borrar(@Path("id") id: Int)
}
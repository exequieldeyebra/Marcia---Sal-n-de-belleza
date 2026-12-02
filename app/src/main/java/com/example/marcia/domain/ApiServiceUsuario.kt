package com.example.marcia.domain

import androidx.room.Delete
import com.example.marcia.data.Empleado
import com.example.marcia.data.Usuario
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ApiServiceUsuario {
    // GET: Obtiene recurso por ID

    @GET("/api/empleados")
    suspend fun obtenerUsuarios(): List<Empleado>
    @GET("/api/empleados/{id}")
    suspend fun obtenerUsuario(@Path("id") userId: Int): Empleado

    // POST: Crea nuevo recurso enviando objeto JSON
    @POST("/api/empleados")
    suspend fun crearUsuario(@Body usuario: Empleado): Response<Empleado>

    // PUT: Actualiza recurso existente
    @PUT("/api/empleados/{id}")
    suspend fun actualizarUsuario(
        @Path("id") userId: Int,
        @Body usuario: Empleado
    ): Response<Empleado>

    @DELETE("/api/empleados/{id}")
    suspend fun eliminarEmpleado(
        @Path("id") userId: Int
    ): Response<Empleado>
}
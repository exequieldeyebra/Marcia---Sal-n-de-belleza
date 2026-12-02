package com.example.marcia.domain

import com.example.marcia.data.Empleado
import com.example.marcia.data.Usuario
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class UsuarioService {

    private val retrofitUsuario = Retrofit.Builder()
        //Aqui se coloca la direccion ip o dominio del backend
        .baseUrl("http://192.168.100.18:8080/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val apiService = retrofitUsuario.create(ApiServiceUsuario::class.java)

    suspend fun obtenerUsuarios() : List<Empleado>{
        return apiService.obtenerUsuarios()
    }

    suspend fun obtenerUsuario(idUsuario: Int): Empleado {

        return apiService.obtenerUsuario(idUsuario)
    }

    suspend fun crearUsuario(emp : Empleado) : Boolean{
        return apiService.crearUsuario(emp).isSuccessful
    }

    suspend fun actualizarUsuario(emp : Empleado) : Boolean{
        return apiService.actualizarUsuario(emp.id,emp).isSuccessful
    }

    suspend fun eliminarUsuario(empId : Int) : Boolean{
        return apiService.eliminarEmpleado(empId).isSuccessful
    }
}
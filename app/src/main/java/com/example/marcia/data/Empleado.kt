package com.example.marcia.data

/**
 * Representa a un empleado del salón vinculado a un [Usuario] base.
 * Se agrega [direccion] directamente en esta entidad para guardar el domicilio
 * del empleado y poder abrirlo en el mapa sin ensuciar el modelo genérico de [Usuario].
 */
data class Empleado(
    var id: Int = 0,
    var UsuarioId: Usuario = Usuario(),
    var role: String = "",
    // Domicilio en texto libre para mostrarlo como línea clickeable y enviarlo al mapa
    var direccion: String = "",
    var shifts: String = "",
    var rating: String = ""
)
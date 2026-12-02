package com.example.marcia.data

/**
 * Representa a un empleado del salón.
 * Se desnormalizó la base conceptual de datos para que [Empleado]
 * contenga directamente sus datos personales (nombre, apellido, dni)
 * sin requerir una entidad [Usuario] separada.
 */
data class Empleado(
    var id: Int = 0,
    var nombre: String = "",
    var apellido: String = "",
    var dni: Int = 0,
    var role: String = "",
    // Domicilio en texto libre para mostrarlo como línea clickeable y enviarlo al mapa
    var direccion: String = "",
    var shifts: String = "",
    var rating: String = ""
)

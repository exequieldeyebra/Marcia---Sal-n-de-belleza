package com.example.marcia.ui.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.marcia.data.Empleado
import com.example.marcia.data.Usuario
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * ViewModel encargado de administrar la lista y los formularios de alta/edición
 * de empleados en memoria, incluyendo su domicilio para abrirlo en el mapa.
 */
class EmpleadosViewModel : ViewModel() {

    val listadoEmpleados = mutableStateListOf<Empleado>()

    // Estado reactivo del empleado en alta o edición (incluye role y direccion)
    private val _state = MutableStateFlow(Empleado())
    private val _stateUsuario = MutableStateFlow(Usuario())

    val state: StateFlow<Empleado> = _state.asStateFlow()
    val stateUsuario: StateFlow<Usuario> = _stateUsuario.asStateFlow()

    fun onNombreChange(v: String) { _stateUsuario.update { it.copy(nome = v) } }
    fun onApellidoChange(v: String) { _stateUsuario.update { it.copy(apellido = v) } }
    fun onDniChange(v: String) { _stateUsuario.update { it.copy(dni = v) } }
    fun onRolChange(v: String) { _state.update { it.copy(role = v) } }

    // Actualiza la dirección del empleado en el formulario actual
    fun onDireccionChange(v: String) {
        _state.update { it.copy(direccion = v) }
    }

    val empleadoSeleccionado = mutableSetOf<Empleado>()

    init {
        cargarEmpleados()
    }

    fun cargarEmpleados() {
        if (listadoEmpleados.isEmpty()) {
            listadoEmpleados.addAll(
                listOf(
                    // Se pasan los argumentos por nombre para mantener claridad al sumar "direccion"
                    Empleado(
                        id = 1,
                        UsuarioId = Usuario(id = 1, nome = "Joaquin", apellido = "Navarrete", dni = "12345678"),
                        role = "Estilista",
                        direccion = "Av. Belgrano Sur 450, Santiago del Estero",
                        shifts = "4 turnos hoy",
                        rating = "4.67"
                    ),
                    Empleado(
                        id = 2,
                        UsuarioId = Usuario(id = 2, nome = "Baltasar", apellido = "Elli", dni = "87654321"),
                        role = "Peluquero",
                        direccion = "24 de Septiembre 320, Santiago del Estero",
                        shifts = "1 turnos hoy",
                        rating = "4.50"
                    ),
                    Empleado(
                        id = 3,
                        UsuarioId = Usuario(id = 3, nome = "Exequiel", apellido = "De Yebra", dni = "11223344"),
                        role = "Barbero",
                        direccion = "Rivadavia 815, Santiago del Estero",
                        shifts = "3 turnos hoy",
                        rating = "4.80"
                    )
                )
            )
        }
    }

    fun prepararNuevoRegistro() {
        _state.value = Empleado()
        _stateUsuario.value = Usuario()
    }

    // Al copiar "empleado", su "direccion" ya viaja adentro de "_state"
    fun seleccionarEmpleadoParaEdicion(empleado: Empleado) {
        _state.value = empleado.copy()
        _stateUsuario.value = empleado.UsuarioId.copy()
    }

    // Usa "_state.value.copy(...)", por lo que conserva la "direccion" ingresada en el alta
    fun agregarEmpleado() {
        val nuevoId = (listadoEmpleados.maxOfOrNull { it.id } ?: 0) + 1
        val nuevoEmpleado = _state.value.copy(
            id = nuevoId,
            UsuarioId = _stateUsuario.value,
            shifts = "0 turnos hoy",
            rating = "5.00"
        )
        listadoEmpleados.add(nuevoEmpleado)

        prepararNuevoRegistro()
    }

    // También parte de "_state.value.copy(...)", manteniendo la "direccion" editada
    fun guardarEdicionEmpleado() {
        val idEditando = _state.value.id
        val index = listadoEmpleados.indexOfFirst { it.id == idEditando }
        if (index != -1) {
            val empleadoEditado = _state.value.copy(
                UsuarioId = _stateUsuario.value
            )
            listadoEmpleados[index] = empleadoEditado
        }
        prepararNuevoRegistro()
    }

    fun eliminarEmpleado(empleado: Empleado) {
        listadoEmpleados.remove(empleado)
    }
}
package com.example.marcia.ui.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.marcia.data.Empleado
import com.example.marcia.domain.UsuarioService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * ViewModel encargado de administrar la lista y los formularios de alta/edición
 * de empleados en memoria, incluyendo sus datos personales y domicilio.
 */
class EmpleadosViewModel(
    usServ : UsuarioService = UsuarioService()
) : ViewModel() {

    val listadoEmpleados = mutableStateListOf<Empleado>()

    val service = usServ
    // Estado reactivo del empleado en alta o edición
    private val _state = MutableStateFlow(Empleado())
    val state: StateFlow<Empleado> = _state.asStateFlow()

    // Estado reactivo para notificar errores a la vista
    private val _mensajeError = MutableStateFlow<String?>(null)
    val mensajeError: StateFlow<String?> = _mensajeError.asStateFlow()

    fun limpiarMensajeError() {
        _mensajeError.value = null
    }

    fun onNombreChange(v: String) { _state.update { it.copy(nombre = v) } }
    fun onApellidoChange(v: String) { _state.update { it.copy(apellido = v) } }
    fun onDniChange(v: String) {
        val dniParsed = v.filter { it.isDigit() }.toIntOrNull() ?: 0
        _state.update { it.copy(dni = dniParsed) }
    }
    fun onRolChange(v: String) { _state.update { it.copy(role = v) } }
    fun onDireccionChange(v: String) { _state.update { it.copy(direccion = v) } }

    val empleadoSeleccionado = mutableSetOf<Empleado>()

    init {
        traerEmpleados()
    }

    fun traerEmpleados() {
        viewModelScope.launch {
            try {
                val usuarios = service.obtenerUsuarios()
                listadoEmpleados.clear()
                listadoEmpleados.addAll(usuarios)
            } catch (e: Exception) {
                _mensajeError.value = "No se pudieron obtener los empleados. ${e.localizedMessage ?: ""}"
            }
        }
    }

    fun prepararNuevoRegistro() {
        _state.value = Empleado()
    }

    fun seleccionarEmpleadoParaEdicion(empleado: Empleado) {
        _state.value = empleado.copy()
    }

    fun agregarEmpleado() {
        viewModelScope.launch {
            try {
                val nuevoEmpleado = _state.value.copy(
                    shifts = if (_state.value.shifts.isBlank()) "0 turnos hoy" else _state.value.shifts,
                    rating = if (_state.value.rating.isBlank()) "5.00" else _state.value.rating
                )
                val exito = service.crearUsuario(nuevoEmpleado)
                if (exito) {
                    traerEmpleados()
                    prepararNuevoRegistro()
                } else {
                    _mensajeError.value = "No se pudo realizar el registro del empleado."
                }
            } catch (e: Exception) {
                _mensajeError.value = "No se pudo crear el empleado. ${e.localizedMessage ?: "Error de red"}"
            }
        }
    }

    fun guardarEdicionEmpleado() {
        viewModelScope.launch {
            try {
                val empleadoEditado = _state.value.copy()
                val exito = service.actualizarUsuario(empleadoEditado)
                if (exito) {
                    traerEmpleados()
                    prepararNuevoRegistro()
                } else {
                    _mensajeError.value = "No se pudo actualizar el empleado."
                }
            } catch (e: Exception) {
                _mensajeError.value = "No se pudo actualizar el empleado. ${e.localizedMessage ?: "Error de red"}"
            }
        }
    }

    fun eliminarEmpleado(empleado: Empleado) {
        viewModelScope.launch {
            try {
                val exito = service.eliminarUsuario(empleado.id)
                if (exito) {
                    traerEmpleados()
                } else {
                    _mensajeError.value = "No se pudo eliminar el empleado."
                }
            } catch (e: Exception) {
                _mensajeError.value = "No se pudo eliminar el empleado. ${e.localizedMessage ?: "Error de red"}"
            }
        }
    }
}

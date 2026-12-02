package com.example.marcia.ui.screen.Empleados

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.marcia.data.Empleado

import androidx.compose.material.icons.filled.Delete

/**
 * Contenido del modal para consultar y modificar los datos de un empleado existente.
 */
@Composable
fun DetalleEmpleadoContent(
    empleadoState: Empleado,
    onNombreChange: (String) -> Unit,
    onApellidoChange: (String) -> Unit,
    onDniChange: (String) -> Unit,
    onRolChange: (String) -> Unit,
    onDireccionChange: (String) -> Unit = {},
    onConfirmar: () -> Unit,
    onDismiss: () -> Unit,
    onEliminar: (() -> Unit)? = null
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 24.dp, end = 24.dp, top = 8.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        EncabezadoModal(
            icono = Icons.Default.Person,
            titulo = "Detalle / Modificación",
            onDismiss = onDismiss
        )

        HorizontalDivider(color = MaterialTheme.colorScheme.surfaceVariant, thickness = 1.dp)

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            CustomFormField(
                label = "NOMBRE",
                placeholder = "Ej: Camila",
                value = empleadoState.nombre,
                onInputChange = onNombreChange,
                modifier = Modifier.weight(1f)
            )
            CustomFormField(
                label = "APELLIDO",
                placeholder = "Ej: Ponce",
                value = empleadoState.apellido,
                onInputChange = onApellidoChange,
                modifier = Modifier.weight(1f)
            )
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            CustomFormField(
                label = "DNI",
                placeholder = "Sin puntos",
                value = if (empleadoState.dni == 0) "" else empleadoState.dni.toString(),
                onInputChange = onDniChange,
                modifier = Modifier.weight(1f)
            )
            CustomFormField(
                label = "SERVICIO / ROL",
                value = empleadoState.role,
                onInputChange = onRolChange,
                placeholder = "Ej: Lashista",
                modifier = Modifier.weight(1f)
            )
        }

        // Campo editable para actualizar el domicilio del empleado
        CustomFormField(
            label = "DOMICILIO (MAPS)",
            value = empleadoState.direccion,
            onInputChange = onDireccionChange,
            placeholder = "Ej: 24 de Septiembre 320, Santiago del Estero",
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            if (onEliminar != null) {
                OutlinedButton(
                    onClick = onEliminar,
                    modifier = Modifier
                        .weight(1f)
                        .height(52.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Icon(imageVector = Icons.Default.Delete, contentDescription = "Eliminar", modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Eliminar", style = MaterialTheme.typography.titleMedium)
                }
            }

            Button(
                onClick = onConfirmar,
                modifier = Modifier
                    .weight(if (onEliminar != null) 1.5f else 1f)
                    .height(52.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            ) {
                Icon(imageVector = Icons.Default.Check, contentDescription = null, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("Guardar Cambios", style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DetalleEmpleadoContentPreview() {
    DetalleEmpleadoContent(
        empleadoState = Empleado(nombre = "Baltasar", apellido = "De Yebra", dni = 12345678, role = "Peluquero", direccion = "24 de Septiembre 320, Santiago del Estero"),
        onNombreChange = {},
        onApellidoChange = {},
        onDniChange = {},
        onRolChange = {},
        onDireccionChange = {},
        onConfirmar = {},
        onDismiss = {}
    )
}

package com.beautytime.app.ui.cliente

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun AgendarCitaScreen() {

    var fecha by remember { mutableStateOf("") }
    var hora by remember { mutableStateOf("") }
    var servicio by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }
    var exito by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text("Agendar cita", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(
            value = fecha,
            onValueChange = { fecha = it },
            label = { Text("Fecha") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = hora,
            onValueChange = { hora = it },
            label = { Text("Hora") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = servicio,
            onValueChange = { servicio = it },
            label = { Text("Servicio") },
            modifier = Modifier.fillMaxWidth()
        )

        if (error.isNotEmpty()) {
            Text(text = error, color = Color.Red)
        }

        if (exito) {
            Text(
                text = "Cita agendada correctamente",
                color = Color.Green
            )
        }

        Button(
            onClick = {
                error = ""
                exito = false

                if (fecha.isBlank() || hora.isBlank() || servicio.isBlank()) {
                    error = "Completa todos los campos"
                } else {
                    exito = true
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Agendar")
        }
    }
}

package com.beautytime.app.ui.prestador

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.beautytime.app.ui.model.CitasRepository

@Composable
fun VerCitasScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {

        Text(
            text = "Citas Agendadas",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        CitasRepository.citas.forEach { cita ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Cliente: ${cita.cliente}")
                    Text("Servicio: ${cita.servicio}")
                    Text("Fecha: ${cita.fecha}")
                    Text("Hora: ${cita.hora}")
                }
            }
        }
    }
}


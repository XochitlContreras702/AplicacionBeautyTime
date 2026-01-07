package com.beautytime.app.ui.admin

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ServiciosScreen() {
    val servicios = remember {
        mutableStateListOf("Corte", "Tinte", "Peinado")
    }

    Column(modifier = Modifier.padding(24.dp)) {

        Text("Servicios", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        servicios.forEach {
            Text("• $it")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            servicios.add("Servicio nuevo")
        }) {
            Text("Agregar servicio")
        }
    }
}

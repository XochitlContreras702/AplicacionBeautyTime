package com.beautytime.app.ui.admin

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PreciosScreen() {
    val precios = remember {
        mutableStateListOf("Corte - $150", "Tinte - $500")
    }

    Column(modifier = Modifier.padding(24.dp)) {

        Text("Lista de precios", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        precios.forEach {
            Text("• $it")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            precios.add("Servicio - $0")
        }) {
            Text("Agregar precio")
        }
    }
}

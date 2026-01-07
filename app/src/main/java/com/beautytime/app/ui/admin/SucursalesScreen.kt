package com.beautytime.app.ui.admin

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SucursalesScreen() {
    val sucursales = remember {
        mutableStateListOf("Sucursal Centro", "Sucursal Norte")
    }

    Column(modifier = Modifier.padding(24.dp)) {

        Text("Sucursales", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        sucursales.forEach {
            Text("• $it")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            sucursales.add("Sucursal nueva")
        }) {
            Text("Agregar sucursal")
        }
    }
}

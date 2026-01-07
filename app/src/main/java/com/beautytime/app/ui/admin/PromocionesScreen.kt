package com.beautytime.app.ui.admin

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PromocionesScreen() {
    val promociones = remember {
        mutableStateListOf("10% en cortes", "2x1 en peinados")
    }

    Column(modifier = Modifier.padding(24.dp)) {

        Text("Promociones", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        promociones.forEach {
            Text("• $it")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            promociones.add("Nueva promoción")
        }) {
            Text("Agregar promoción")
        }
    }
}

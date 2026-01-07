package com.beautytime.app.ui.admin

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.beautytime.app.ui.session.UserSession

@Composable
fun AdminMenuScreen(
    onSucursales: () -> Unit,
    onServicios: () -> Unit,
    onPromociones: () -> Unit,
    onPrecios: () -> Unit,
    onLogout: () -> Unit
) {

    // 🔐 Validación por rol
    if (UserSession.rol != "ADMIN") {
        Text(
            text = "Acceso no autorizado",
            color = Color.Red
        )
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text(
            text = "Menú Administrador",
            style = MaterialTheme.typography.headlineMedium
        )

        // ✅ BOTONES CORRECTAMENTE CONECTADOS
        Button(onClick = onSucursales) {
            Text("Gestionar sucursales")
        }

        Button(onClick = onServicios) {
            Text("Gestionar servicios")
        }

        Button(onClick = onPromociones) {
            Text("Gestionar promociones")
        }

        Button(onClick = onPrecios) {
            Text("Gestionar precios")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onLogout,
            colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
        ) {
            Text("Cerrar sesión")
        }
    }
}

package com.beautytime.app.ui.cliente

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import com.beautytime.app.ui.session.UserSession

@Composable
fun ClienteMenuScreen(
    onAgendarCita: () -> Unit,
    onLogout: () -> Unit
) {
    if (UserSession.rol != "CLIENTE") {
        Text("Acceso no autorizado", color = Color.Red)
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Menú Cliente", style = MaterialTheme.typography.headlineMedium)

        Button(onClick = onAgendarCita) {
            Text("Agendar cita")
        }

        Button(onClick = onLogout) {
            Text("Cerrar sesión")
        }
    }
}

package com.beautytime.app.ui.prestador

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import com.beautytime.app.ui.session.UserSession

@Composable
fun PrestadorMenuScreen(
    onVerCitas: () -> Unit,
    onLogout: () -> Unit
) {
    if (UserSession.rol != "PRESTADOR") {
        Text("Acceso no autorizado", color = Color.Red)
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Menú Prestador", style = MaterialTheme.typography.headlineMedium)

        Button(onClick = onVerCitas) {
            Text("Ver citas")
        }

        Button(onClick = onLogout) {
            Text("Cerrar sesión")
        }
    }
}

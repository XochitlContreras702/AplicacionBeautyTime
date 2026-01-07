package com.beautytime.app.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.beautytime.app.ui.session.UserSession


@Composable
fun LoginScreen(
    onLoginAdmin: () -> Unit,
    onLoginCliente: () -> Unit,
    onLoginPrestador: () -> Unit,
    onRegistro: () -> Unit,
    onCambiarPassword: () -> Unit
) {
    var correo by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }
    var rol by remember { mutableStateOf("") }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        // 🔹 SECCIÓN INICIAR SESIÓN
        Text("Iniciar sesión", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(
            value = correo,
            onValueChange = { correo = it },
            label = { Text("Correo") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Contraseña") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                error = ""

                if (correo.isBlank() || password.isBlank()) {
                    error = "Todos los campos son obligatorios"
                    return@Button
                }

                UserSession.rol = when {
                    correo.contains("admin", ignoreCase = true) -> "ADMIN"
                    correo.contains("prestador", ignoreCase = true) -> "PRESTADOR"
                    else -> "CLIENTE"
                }

                when (UserSession.rol) {
                    "ADMIN" -> onLoginAdmin()
                    "PRESTADOR" -> onLoginPrestador()
                    "CLIENTE" -> onLoginCliente()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Iniciar sesión")
        }



        if (error.isNotEmpty()) {
            Text(text = error, color = Color.Red)
        }

        Divider(thickness = 1.dp)

        // 🔹 SECCIÓN ROLES
        Text("Entrar como", style = MaterialTheme.typography.titleMedium)

        OutlinedButton(
            onClick = onLoginCliente,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cliente")
        }

        OutlinedButton(
            onClick = onLoginAdmin,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Administrador")
        }

        OutlinedButton(
            onClick = onLoginPrestador,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Prestador de servicio")
        }

        TextButton(onClick = onCambiarPassword) {
            Text("¿Olvidaste tu contraseña?")
        }

        TextButton(onClick = onRegistro) {
            Text("Registrarse")
        }
    }
}

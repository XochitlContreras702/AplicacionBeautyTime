package com.beautytime.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.beautytime.app.ui.*
import com.beautytime.app.ui.admin.*
import com.beautytime.app.ui.cliente.*
import com.beautytime.app.ui.prestador.*
import com.beautytime.app.ui.general.CambiarPasswordScreen
import com.beautytime.app.ui.session.UserSession

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Rutas.BIENVENIDA
    ) {

        // ---------------- BIENVENIDA ----------------
        composable(Rutas.BIENVENIDA) {
            BienvenidaScreen(
                onLogin = { navController.navigate(Rutas.LOGIN) }
            )
        }

        // ---------------- LOGIN ----------------
        composable(Rutas.LOGIN) {
            LoginScreen(
                onLoginAdmin = { navController.navigate(Rutas.ADMIN_MENU) },
                onLoginCliente = { navController.navigate(Rutas.CLIENTE_MENU) },
                onLoginPrestador = { navController.navigate(Rutas.PRESTADOR_MENU) },
                onRegistro = { navController.navigate(Rutas.REGISTRO) },
                onCambiarPassword = { navController.navigate(Rutas.CAMBIAR_PASSWORD) }
            )
        }

        // ---------------- CAMBIAR PASSWORD ----------------
        composable(Rutas.CAMBIAR_PASSWORD) {
            CambiarPasswordScreen(
                onPasswordCambiado = {
                    navController.navigate(Rutas.LOGIN)
                }
            )
        }

        // ---------------- REGISTRO ----------------
        composable(Rutas.REGISTRO) {
            RegistroScreen(
                onRegistroExitoso = {
                    navController.navigate(Rutas.LOGIN)
                }
            )
        }

        // ---------------- ADMIN ----------------
        composable(Rutas.ADMIN_MENU) {
            AdminMenuScreen(
                onSucursales = { navController.navigate(Rutas.SUCURSALES) },
                onServicios = { navController.navigate(Rutas.SERVICIOS) },
                onPromociones = { navController.navigate(Rutas.PROMOCIONES) },
                onPrecios = { navController.navigate(Rutas.PRECIOS) },
                onLogout = {
                    UserSession.rol = ""
                    navController.navigate(Rutas.LOGIN) {
                        popUpTo(0)
                    }
                }
            )
        }

        composable(Rutas.SUCURSALES) { SucursalesScreen() }
        composable(Rutas.SERVICIOS) { ServiciosScreen() }
        composable(Rutas.PROMOCIONES) { PromocionesScreen() }
        composable(Rutas.PRECIOS) { PreciosScreen() }

        // ---------------- CLIENTE ----------------
        composable(Rutas.CLIENTE_MENU) {
            ClienteMenuScreen(
                onAgendarCita = {
                    navController.navigate(Rutas.AGENDAR_CITA)
                },
                onLogout = {
                    UserSession.rol = ""
                    navController.navigate(Rutas.LOGIN) {
                        popUpTo(0)
                    }
                }
            )
        }

        composable(Rutas.AGENDAR_CITA) {
            AgendarCitaScreen()
        }

        // ---------------- PRESTADOR ----------------
        composable(Rutas.PRESTADOR_MENU) {
            PrestadorMenuScreen(
                onVerCitas = {
                    navController.navigate(Rutas.VER_CITAS)
                },
                onLogout = {
                    UserSession.rol = ""
                    navController.navigate(Rutas.LOGIN) {
                        popUpTo(0)
                    }
                }
            )
        }

        composable(Rutas.VER_CITAS) {
            VerCitasScreen()
        }
    }
}




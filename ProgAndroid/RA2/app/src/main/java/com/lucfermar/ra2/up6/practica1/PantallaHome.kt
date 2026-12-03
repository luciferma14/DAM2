package com.lucfermar.ra2.up6.practica1

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlin.system.exitProcess

// ---------------------------------------------------------------
// RUTAS SEGURAS (sealed class)
// ---------------------------------------------------------------
sealed class Pantalla(val ruta: String) {
    object Home : Pantalla("home")
    object Perfil : Pantalla("perfil")
}

// ---------------------------------------------------------------
// NAVEGACIÓN (la llama MainActivity)
// ---------------------------------------------------------------
@Composable
fun PantallaHome() {
    val navController = rememberNavController()

    // Una única instancia del ViewModel compartida por la navegación
    val perfilViewModel: PerfilViewModel = viewModel()

    NavHost(navController, startDestination = Pantalla.Home.ruta) {
        composable(Pantalla.Home.ruta) {
            PantallaHome(navController)
        }
        composable(Pantalla.Perfil.ruta) {
            PantallaPerfil(navController, perfilViewModel)
        }
    }
}

// ---------------------------------------------------------------
// HOME
// ---------------------------------------------------------------
@Composable
fun PantallaHome(navController: NavController) {
    var mostrarDialogo by remember { mutableStateOf(false) }

    // Intercepta el botón físico "atrás"
    BackHandler {
        mostrarDialogo = true
    }

    if (mostrarDialogo) {
        AlertDialog(
            onDismissRequest = { mostrarDialogo = false },
            title = { Text("¿Salir de la app?") },
            text = { Text("¿Seguro que quieres cerrar la aplicación?") },
            confirmButton = {
                Button(onClick = { exitProcess(0) }) {
                    Text("Sí")
                }
            },
            dismissButton = {
                Button(onClick = { mostrarDialogo = false }) {
                    Text("No")
                }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Bienvenido al inicio")
        Spacer(Modifier.height(16.dp))
        // Desde Home se puede ir al perfil
        Button(onClick = {
            navController.navigate(Pantalla.Perfil.ruta) {
                launchSingleTop = true
            }
        }) {
            Text("Ir al perfil")
        }
    }
}
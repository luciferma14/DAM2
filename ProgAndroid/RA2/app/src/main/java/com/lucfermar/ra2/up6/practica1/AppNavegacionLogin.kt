package com.lucfermar.ra2.up6.practica1

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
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
    object Login : Pantalla("login")
    object Home : Pantalla("home")
    object Perfil : Pantalla("perfil")
}

// ---------------------------------------------------------------
// NAVEGACIÓN (la llama MainActivity)
// ---------------------------------------------------------------
@Composable
fun AppNavegacionLogin() {
    val navController = rememberNavController()

    // Una única instancia del ViewModel compartida por la navegación
    val perfilViewModel: PerfilViewModel = viewModel()

    NavHost(navController, startDestination = Pantalla.Login.ruta) {
        composable(Pantalla.Login.ruta) {
            PantallaLogin(navController)
        }
        composable(Pantalla.Home.ruta) {
            PantallaHome(navController)
        }
        composable(Pantalla.Perfil.ruta) {
            PantallaPerfil(navController, perfilViewModel)
        }
    }
}

// ---------------------------------------------------------------
// LOGIN
// ---------------------------------------------------------------
@Composable
fun PantallaLogin(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Pantalla de Login", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(16.dp))
        Button(onClick = {
            navController.navigate(Pantalla.Home.ruta) {
                // Eliminamos el login del stack: no se podrá volver atrás a él
                popUpTo(Pantalla.Login.ruta) { inclusive = true }
                launchSingleTop = true
            }
        }) {
            Text("Iniciar sesión")
        }
    }
}

// ---------------------------------------------------------------
// HOME (con botón para ir al perfil)
// ---------------------------------------------------------------
@Composable
fun PantallaHome(navController: NavController) {
    var mostrarDialogo by remember { mutableStateOf(false) }

    // Intercepta el botón físico "atrás" para confirmar la salida de la app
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
        Text("Bienvenido al inicio", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(24.dp))
        Button(onClick = {
            navController.navigate(Pantalla.Perfil.ruta) {
                launchSingleTop = true // evita duplicar el perfil en el stack
            }
        }) {
            Icon(Icons.Default.Person, contentDescription = null)
            Spacer(Modifier.size(8.dp))
            Text("Ir a mi perfil")
        }
    }
}

// ---------------------------------------------------------------
// PERFIL
// ---------------------------------------------------------------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaPerfil(navController: NavController, viewModel: PerfilViewModel) {
    val context = LocalContext.current

    // Cuando el usuario ya ha intentado guardar/salir, se marcan en rojo los campos vacíos.
    // rememberSaveable para que no se pierda al rotar.
    var intentado by rememberSaveable { mutableStateOf(false) }
    var mostrarAviso by rememberSaveable { mutableStateOf(false) }

    // Lógica común para el botón físico "atrás" y la flecha de la barra superior
    fun intentarVolver() {
        if (viewModel.camposObligatoriosCompletos()) {
            navController.popBackStack()
        } else {
            intentado = true
            mostrarAviso = true // no se puede salir: faltan campos obligatorios
        }
    }

    // Intercepta el botón físico "atrás"
    BackHandler {
        intentarVolver()
    }

    if (mostrarAviso) {
        AlertDialog(
            onDismissRequest = { mostrarAviso = false },
            title = { Text("Faltan datos") },
            text = { Text("Debes rellenar los campos obligatorios (*) antes de salir del perfil.") },
            confirmButton = {
                Button(onClick = { mostrarAviso = false }) {
                    Text("Entendido")
                }
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mi perfil") },
                navigationIcon = {
                    IconButton(onClick = { intentarVolver() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(24.dp))

            // Avatar circular, como en las apps habituales
            Box(
                modifier = Modifier
                    .size(96.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Foto de perfil",
                    modifier = Modifier.size(56.dp),
                    tint = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }

            Spacer(Modifier.height(24.dp))

            CampoPerfil(
                valor = viewModel.nombre,
                onCambio = { viewModel.actualizarNombre(it) },
                etiqueta = "Nombre *",
                error = intentado && viewModel.nombre.isBlank()
            )
            CampoPerfil(
                valor = viewModel.apellidos,
                onCambio = { viewModel.actualizarApellidos(it) },
                etiqueta = "Apellidos *",
                error = intentado && viewModel.apellidos.isBlank()
            )
            CampoPerfil(
                valor = viewModel.email,
                onCambio = { viewModel.actualizarEmail(it) },
                etiqueta = "Correo electrónico *",
                teclado = KeyboardType.Email,
                error = intentado && viewModel.email.isBlank()
            )
            CampoPerfil(
                valor = viewModel.telefono,
                onCambio = { viewModel.actualizarTelefono(it) },
                etiqueta = "Teléfono (opcional)",
                teclado = KeyboardType.Phone,
                error = false
            )

            Spacer(Modifier.height(24.dp))

            Button(
                onClick = {
                    if (viewModel.camposObligatoriosCompletos()) {
                        Toast.makeText(
                            context,
                            "La información se ha guardado correctamente",
                            Toast.LENGTH_SHORT
                        ).show()
                    } else {
                        intentado = true
                        Toast.makeText(
                            context,
                            "Rellena los campos obligatorios",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar")
            }

            Spacer(Modifier.height(8.dp))

            OutlinedButton(
                onClick = { intentarVolver() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Volver al inicio")
            }

            Spacer(Modifier.height(24.dp))
        }
    }
}

// Campo de texto reutilizable para el formulario del perfil
@Composable
private fun CampoPerfil(
    valor: String,
    onCambio: (String) -> Unit,
    etiqueta: String,
    error: Boolean,
    teclado: KeyboardType = KeyboardType.Text
) {
    OutlinedTextField(
        value = valor,
        onValueChange = onCambio,
        label = { Text(etiqueta) },
        isError = error,
        supportingText = { if (error) Text("Campo obligatorio") },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = teclado),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    )
}
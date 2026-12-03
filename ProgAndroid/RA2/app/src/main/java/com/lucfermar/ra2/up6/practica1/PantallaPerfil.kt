package com.lucfermar.ra2.up6.practica1

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

// ---------------------------------------------------------------
// VALIDACIONES CON REGEX DE KOTLIN
// Los Regex se declaran fuera de las funciones para no compilarlos
// en cada pulsación (tip de rendimiento)
// ---------------------------------------------------------------
private val NOMBRE_REGEX = "^[A-Za-zÁÉÍÓÚáéíóúÑñÜü ]+\$".toRegex()
private val EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}\$".toRegex()
private val TELEFONO_REGEX = "^(\\+\\d{1,3} ?)?\\d{9}\$".toRegex()

// Nombre y apellidos: solo letras y espacios
fun esNombreValido(nombre: String): Boolean {
    return nombre.matches(NOMBRE_REGEX)
}

// Email estándar
fun esEmailValido(email: String): Boolean {
    return email.matches(EMAIL_REGEX)
}

// Teléfono: 9 dígitos, con prefijo internacional opcional (+34, +44, +351...)
fun esTelefonoValido(telefono: String): Boolean {
    return telefono.matches(TELEFONO_REGEX)
}

// ---------------------------------------------------------------
// PANTALLA PERFIL
// ---------------------------------------------------------------
@Composable
fun PantallaPerfil(navController: NavController, viewModel: PerfilViewModel) {
    val context = LocalContext.current

    // rememberSaveable: los datos no se pierden al girar la pantalla
    var nombre by rememberSaveable { mutableStateOf("") }
    var apellidos by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var telefono by rememberSaveable { mutableStateOf("") }

    // Pasa a true cuando el usuario intenta guardar o salir con datos incorrectos
    var intentado by rememberSaveable { mutableStateOf(false) }

    // Validación reactiva en tiempo real con remember(valor)
    val nombreValido = remember(nombre) { esNombreValido(nombre) }
    val apellidosValido = remember(apellidos) { esNombreValido(apellidos) }
    val emailValido = remember(email) { esEmailValido(email) }
    val telefonoValido = remember(telefono) { esTelefonoValido(telefono) }

    val todoValido = nombreValido && apellidosValido && emailValido && telefonoValido

    // Si falta algún campo o es incorrecto, el botón "atrás" no sale de la pantalla.
    // Si todo es válido, el BackHandler se desactiva y "atrás" vuelve a Home.
    BackHandler(enabled = !todoValido) {
        intentado = true
        Toast.makeText(
            context,
            "Rellena correctamente todos los campos para poder salir",
            Toast.LENGTH_SHORT
        ).show()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Mi perfil",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(Modifier.height(16.dp))

        CampoPerfil(
            valor = nombre,
            onCambio = { nombre = it },
            etiqueta = "Nombre",
            valido = nombreValido,
            mensajeError = "Introduce un nombre válido (solo letras)",
            intentado = intentado
        )
        CampoPerfil(
            valor = apellidos,
            onCambio = { apellidos = it },
            etiqueta = "Apellidos",
            valido = apellidosValido,
            mensajeError = "Introduce unos apellidos válidos (solo letras)",
            intentado = intentado
        )
        CampoPerfil(
            valor = email,
            onCambio = { email = it },
            etiqueta = "Correo electrónico",
            valido = emailValido,
            mensajeError = "Introduce un formato de correo válido",
            intentado = intentado,
            teclado = KeyboardType.Email
        )
        CampoPerfil(
            valor = telefono,
            onCambio = { telefono = it },
            etiqueta = "Teléfono",
            valido = telefonoValido,
            mensajeError = "Introduce 9 dígitos (puedes empezar por un prefijo, ej: +34)",
            intentado = intentado,
            teclado = KeyboardType.Phone
        )

        Spacer(Modifier.height(24.dp))

        Button(
            onClick = {
                if (todoValido) {
                    Toast.makeText(
                        context,
                        "La información se ha guardado correctamente",
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    intentado = true
                    Toast.makeText(
                        context,
                        "Revisa los campos marcados",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Guardar")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                if (todoValido) {
                    navController.popBackStack()
                } else {
                    intentado = true
                    Toast.makeText(
                        context,
                        "Rellena correctamente todos los campos para poder salir",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Volver atrás")
        }
    }
}

// Campo de texto reutilizable con validación
@Composable
private fun CampoPerfil(
    valor: String,
    onCambio: (String) -> Unit,
    etiqueta: String,
    valido: Boolean,
    mensajeError: String,
    intentado: Boolean,
    teclado: KeyboardType = KeyboardType.Text
) {
    // Error si el usuario escribió algo incorrecto (valor.isNotEmpty() && !valido),
    // o si intentó guardar/salir con el campo vacío
    val mostrarError = (valor.isNotEmpty() || intentado) && !valido

    OutlinedTextField(
        value = valor,
        onValueChange = onCambio,
        label = { Text(etiqueta) },
        isError = mostrarError,
        supportingText = {
            if (mostrarError) {
                Text(if (valor.isEmpty()) "Campo obligatorio" else mensajeError)
            }
        },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = teclado),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    )
}
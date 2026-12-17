package com.lucfermar.ra2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.lucfermar.ra2.ui.theme.RA2Theme
import com.lucfermar.ra2.up7.practica1.PantallaEventos
import com.lucfermar.ra2.up7.practica1.PantallaInicio
import com.lucfermar.ra2.up7.practica1.PantallaPerfil
import com.lucfermar.ra2.up7.practica1.UniDrawer
import com.lucfermar.ra2.up7.practica1.UniFAB
import com.lucfermar.ra2.up7.practica1.UniNavigationBar
import com.lucfermar.ra2.up7.practica1.UniTopAppBar
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RA2Theme {
                val scope = rememberCoroutineScope()
                val drawerEstado = rememberDrawerState(initialValue = DrawerValue.Closed)
                val snackbarEstadoHost = remember { SnackbarHostState() }
                val navController = rememberNavController()

                UniDrawer(drawerEstado) {
                    Scaffold(
                        modifier = Modifier.fillMaxSize(),
                        topBar = {
                            UniTopAppBar(onNavSelected = { scope.launch { drawerEstado.open() } })
                        },
                        bottomBar = { UniNavigationBar(navController) },
                        snackbarHost = { SnackbarHost(hostState = snackbarEstadoHost) },
                        floatingActionButton = {
                            UniFAB(onPublicar = {
                                scope.launch {
                                    snackbarEstadoHost.showSnackbar("Evento publicado con éxito")
                                }
                            })
                        }
                    ) { innerPadding ->
                        NavHost(
                            navController = navController,
                            startDestination = "Inicio",
                            modifier = Modifier.padding(innerPadding)
                        ) {
                            composable("Inicio") { PantallaInicio() }
                            composable("Eventos") { PantallaEventos() }
                            composable("Perfil") { PantallaPerfil() }
                        }
                    }
                }
            }
        }
    }
}
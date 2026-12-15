package com.lucfermar.ra2

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.FabPosition
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import com.lucfermar.ra2.ui.theme.RA2Theme
import com.lucfermar.ra2.up7.MiFAB
import com.lucfermar.ra2.up7.MiModalDrawer
import com.lucfermar.ra2.up7.MiNavigationBar
import com.lucfermar.ra2.up7.MiTopAppBar
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RA2Theme() {
                val scope = rememberCoroutineScope()
                val drawerEstado: DrawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
                val snackbarEstadoHost = remember { SnackbarHostState() }
                val context = LocalContext.current
                MiModalDrawer(drawerEstado) {
                    Scaffold(
                        modifier = Modifier.fillMaxSize(),
                        topBar = { MiTopAppBar{scope.launch{drawerEstado.open()}}
                        },
                        snackbarHost = { SnackbarHost(hostState =
                            snackbarEstadoHost) },
                        floatingActionButton = { MiFAB() },
                        floatingActionButtonPosition = FabPosition.Start,
                        bottomBar = { MiNavigationBar() }
                    )
                { innerPadding ->
                    Box(
                        modifier =
                            Modifier.fillMaxSize().padding(innerPadding).background(Color.Cyan),
                        contentAlignment = Alignment.Center
                    )
                    {
                        Text("Esta es mi vista", modifier = Modifier.clickable {
                            scope.launch {
                                val result =
                                    snackbarEstadoHost.showSnackbar(
                                        message = "Mi corrutina",
                                        actionLabel = "Deshacer"
                                    )
                                if (result == SnackbarResult.ActionPerformed) {
                                    Toast.makeText(context, "Se ha pulsado 'Deshacer'", Toast.LENGTH_SHORT).show()
                                } else {
                                    Toast.makeText(context, "No se ha pulsado 'Deshacer'", Toast.LENGTH_SHORT).show()
                                }
                            }

                        }
                        )
                    }
                }
            }
        }
    }}
}

package com.lucfermar.desinterfaces.pantallasRastro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.R
import com.lucfermar.desinterfaces.FilaCarrusel
import com.lucfermar.desinterfaces.InicioSesion
import com.lucfermar.desinterfaces.ui.theme.DesInterfacesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DesInterfacesTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    //LoginScreen(Modifier.padding(innerPadding))

                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GreetingPreview() {
    //LoginScreen(Modifier.padding())
}
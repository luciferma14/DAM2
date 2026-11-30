package com.lucfermar.desinterfaces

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
import com.lucfermar.desinterfaces.ui.theme.DesInterfacesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DesInterfacesTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    //HolaMundo("Lucía", Modifier.padding(innerPadding))
                    //Boton(Modifier.padding(innerPadding))
                    //Lista(Modifier.padding(innerPadding))
                    //Fila(Modifier.padding(innerPadding))
                    //Circulos(Modifier.padding(innerPadding))
                    //Oferta(Modifier.padding(innerPadding))
                    //InicioSesion(Modifier.padding(innerPadding))
                    //Aviso(Modifier.padding(innerPadding))
                    //CompraAuriculares(Modifier.padding(innerPadding))
                    //DiceGame(Modifier.padding(innerPadding))
                    TragaPerras(Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GreetingPreview() {
    //HolaMundo("Lucía", Modifier.padding(innerPadding))
    //Boton(Modifier.padding(innerPadding))
    //Lista(Modifier.padding(innerPadding))
    //Fila(Modifier.padding(innerPadding))
    //Circulos(Modifier.padding(innerPadding))
    //Oferta(Modifier.padding(innerPadding))
    //InicioSesion(Modifier.padding(innerPadding))
    //Aviso(Modifier.padding(innerPadding))
    //CompraAuriculares(Modifier.padding(innerPadding))
}
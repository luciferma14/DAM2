package com.lucfermar.ra2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.lucfermar.ra2.components.layouts.MiFormularioEjercicio2
import com.lucfermar.ra2.components.layouts.MiFormularioEjercicio5
import com.lucfermar.ra2.up6.NavegacionBasica
import com.lucfermar.ra2.ui.theme.RA2Theme
import com.lucfermar.ra2.up6.AppConParametros
import com.lucfermar.ra2.up6.AppConRutasConstantes

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RA2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    //MiFormularioEjercicio2(modifier = Modifier.fillMaxSize().padding(innerPadding))
                    //MiFormularioEjercicio5(modifier = Modifier.fillMaxSize().padding(innerPadding))
                    //NavegacionBasica(modifier = Modifier.fillMaxSize().padding(innerPadding))
                    //AppConParametros(modifier = Modifier.fillMaxSize().padding(innerPadding))
                    AppConRutasConstantes(modifier = Modifier.fillMaxSize().padding(innerPadding))
                }
            }
        }
    }
}
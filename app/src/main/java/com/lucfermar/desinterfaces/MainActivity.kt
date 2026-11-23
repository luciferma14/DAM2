package com.lucfermar.desinterfaces

import android.R.attr.text
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.AlignmentLine
import androidx.compose.ui.layout.VerticalAlignmentLine
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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
                    Oferta(Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun HolaMundo(name: String, modifier: Modifier) {
    Text(
        text = "Hola, me llamo $name",
        modifier = modifier,
        fontSize = 32.sp,
        fontWeight = FontWeight.Bold,
        color = Color.Blue
    )
}

@Composable
fun Boton(modifier: Modifier) {
    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Button(onClick = {}) {
            Text("Empezar")

        }
    }
}


@Composable
fun Lista(modifier: Modifier) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Lucía Ferrandis")
        Text("2DAM")
        Text("Valencia")
    }
}

@Composable
fun Fila(modifier: Modifier) {
    Row(
        modifier = modifier.fillMaxSize(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Text("A")
        Text("B")
        Text("C")
    }
}

@Composable
fun Circulos(modifier: Modifier) {
    val amarillo = Color(0xFFFFA000)
    val verde = Color(0xFF2E7D32)

    Column(modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(75.dp)
                    .clip(CircleShape)
                    .background(Color.Red)
            ) {
            }
            Box(
                modifier = Modifier
                    .size(75.dp)
                    .clip(CircleShape)
                    .background(color = amarillo)
            ) {
            }
            Box(
                modifier = Modifier
                    .size(75.dp)
                    .clip(CircleShape)
                    .background(color = verde)
            ) {
            }
        }
        Spacer(modifier = Modifier.height(20.dp))

        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Box(
                modifier = Modifier
                    .size(75.dp)
                    .clip(CircleShape)
                    .background(Color.Red)
            ) {
            }
            Box(
                modifier = Modifier
                    .size(75.dp)
                    .clip(CircleShape)
                    .background(color = amarillo)
            ) {
            }
            Box(
                modifier = Modifier
                    .size(75.dp)
                    .clip(CircleShape)
                    .background(color = verde)
            ) {
            }
        }
    }
}

@Composable
fun Oferta(modifier: Modifier){
    Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center){
        Box(Modifier.background(Color.Blue).size(200.dp).padding(5.dp)){
            Text("OFERTA", color = Color.White)
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
                Text("-20 %", color = Color.Yellow, fontSize = 44.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GreetingPreview() {
    //HolaMundo("Lucía", Modifier.padding())
    //Boton(Modifier.padding())
}
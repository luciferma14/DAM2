package com.lucfermar.desinterfaces


import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TragaPerras(modifier: Modifier = Modifier) {

    var resultado1 by remember { mutableStateOf(1) }
    var resultado2 by remember { mutableStateOf(1) }
    var resultado3 by remember { mutableStateOf(1) }

    val image1 = when(resultado1){
        1 -> R.drawable.cereza
        2 -> R.drawable.naranja
        3 -> R.drawable.limon
        4 -> R.drawable.estrella
        else -> R.drawable.siete
    }
    val image2 = when(resultado2){
        1 -> R.drawable.naranja
        2 -> R.drawable.cereza
        3 -> R.drawable.estrella
        4 -> R.drawable.siete
        else -> R.drawable.limon
    }
    val image3 = when(resultado3){
        1 -> R.drawable.siete
        2 -> R.drawable.limon
        3 -> R.drawable.naranja
        4 -> R.drawable.cereza
        else -> R.drawable.estrella
    }

    Column (modifier = Modifier
        .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center)
    {
        Row(

        )
        {
            Image(
                painter = painterResource(id = image1),
                contentDescription = "Dado 1",
                modifier = Modifier.size(100.dp)
            )
            Image(
                painter = painterResource(id = image2),
                contentDescription = "Dado 2",
                modifier = Modifier.size(100.dp)
            )
            Image(
                painter = painterResource(id = image3),
                contentDescription = "Dado 3",
                modifier = Modifier.size(100.dp)
            )
        }

        Spacer(modifier = Modifier.height(50.dp))

        Button(onClick = {
            resultado1 = (1..5).random()
            resultado2 = (1..5).random()
            resultado3 = (1..5).random()
        }) {
            Text("Tirar")
        }

        Spacer(modifier = Modifier.height(45.dp))

        if (image1 == image2 && image2 == image3) {
            Text("¡PREMIO!", fontSize = 40.sp, fontWeight = FontWeight.Bold)
        } else {
            Text("Prueba de nuevo", fontSize = 25.sp)
        }
    }
}
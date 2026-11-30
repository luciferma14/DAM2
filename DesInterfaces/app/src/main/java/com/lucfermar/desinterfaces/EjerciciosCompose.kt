package com.lucfermar.desinterfaces

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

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

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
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
fun Oferta(modifier: Modifier) {
    val azul = Color(0xFF0082C3)

    Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Box(
            Modifier
                .background(color = azul)
                .size(200.dp)
                .padding(5.dp)
        ) {
            Text("OFERTA", color = Color.White)
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("-20 %", color = Color.Yellow, fontSize = 44.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun InicioSesion(modifier: Modifier) {
    val morado = Color(0xFF7D55D9)

    Column(
        modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("MiApp", color = morado, fontSize = 45.sp, fontWeight = FontWeight.Bold)
        Text("Organiza tus tareas del día", color = Color.Black, fontSize = 15.sp)
    }

    Column(
        modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Bottom,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Button(
            onClick = {},
            modifier = Modifier.width(300.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = morado
            )
        ) {
            Text("Iniciar sesión")
        }

        OutlinedButton(
            onClick = {},
            modifier = Modifier.width(300.dp),
            border = BorderStroke(1.dp, morado)
        ) {
            Text("Crear cuenta")
        }

        TextButton(onClick = {}) {
            Text("Continuar como Invitado", color = morado)
        }
    }
}


@Composable
fun Aviso(modifier: Modifier) {
    val rojoFlojo = Color(0xFFFAE8E8)

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    )
    {
        Column(
            modifier = Modifier
                .height(200.dp)
                .width(300.dp)
                .background(
                    rojoFlojo,
                    RoundedCornerShape(16.dp)
                )
                .padding(15.dp)
        ) {
            Text(
                "¿Eliminar el archivo?",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Left
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text("Se borrará 'foto_imaginaria.png'", fontSize = 15.sp)
            Text("Esta acción no se podrá deshacer", fontSize = 15.sp)

            Spacer(modifier = Modifier.height(50.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {

                TextButton(onClick = {}) {
                    Text("Cancelar", color = Color.DarkGray)
                }

                Button(
                    onClick = {},
                    modifier = Modifier.width(100.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Red
                    )
                ) {
                    Text("Eliminar")
                }
            }
        }
    }
}

@Composable
fun CompraAuriculares(modifier: Modifier) {

    val verdeFlojo = Color(0xFFE1FFDB)
    val precio = Color(0xFF5DBA67)
    val morado = Color(0xFF7D55D9)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center

    ) {
        Image(
            painter = painterResource(id = R.drawable.logoandroid),
            contentDescription = "Auriculares inalámbricos",
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .background(color = verdeFlojo)
                .padding(32.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            "Auriculares Inalámbricos",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text("49.99 €", fontSize = 23.sp, color = precio, fontWeight = FontWeight.Medium)

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            "Sonido envolvente, 30 horas de batería y cancelación de ruido",
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(20.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth().padding(20.dp),
            horizontalArrangement = Arrangement.Center
        ) {

            Button(
                onClick = {},
                modifier = Modifier.width(110.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = morado
                )
            ) {
                Text("Comprar")
            }

            Spacer(modifier = Modifier.width(24.dp))
            OutlinedButton(onClick = {}) {
                Text("Favorito", color = morado)
            }
        }
    }
}
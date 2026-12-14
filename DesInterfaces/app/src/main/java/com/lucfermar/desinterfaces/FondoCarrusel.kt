package com.lucfermar.desinterfaces

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun FilaCarrusel(fotos: List<Int>, haciaIzquierda: Boolean) {
    val ancho = fotos.size * 192f // 180 + 12
    val animacion = rememberInfiniteTransition(label = "fila")
    val x by animacion.animateFloat(
        initialValue = if (haciaIzquierda) 0f else -ancho,
        targetValue = if (haciaIzquierda) -ancho else 0f,
        animationSpec = infiniteRepeatable(tween(15000, easing = LinearEasing)),
        label = "x"
    )
    Column(verticalArrangement = Arrangement.Center)
    {
        Row(
            modifier = Modifier
                .wrapContentWidth(Alignment.Start, unbounded = true)
                .offset(x = x.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            (fotos + fotos + fotos).forEach { foto ->
                Image(
                    painter = painterResource(foto),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(180.dp)
                        .clip(RoundedCornerShape(16.dp))
                )
            }
        }
    }
}

@Composable
fun FondoCarrusel(fotos: List<Int>) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .rotate(-20f)
            .scale(1.4f)
            .background(color= Color.Black),
        verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically)
    ) {
        FilaCarrusel(fotos, haciaIzquierda = true)
        FilaCarrusel(fotos, haciaIzquierda = false)
        FilaCarrusel(fotos, haciaIzquierda = true)
    }
}

@Composable
fun Login(modifier: Modifier){
    var nombre by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }
    var verContrasena by remember { mutableStateOf(false) }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(17.dp),
        contentAlignment = Alignment.Center
    )
    {
        Column(
            modifier = modifier
                .width(300.dp)
                .padding(15.dp)
                .background(color = Color.White.copy(alpha = 0.9f),
                    RoundedCornerShape(16.dp)),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text("Inicia sesión",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                modifier= Modifier.padding(7.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                value = nombre,
                onValueChange = { correo = it },
                label = { Text("Nombre usuario") },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(7.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                value = correo,
                onValueChange = { correo = it },
                label = { Text("Correo electrónico") },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(7.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                value = contrasena,
                onValueChange = { contrasena = it },
                label = { Text("Contraseña") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                visualTransformation = if (verContrasena) VisualTransformation.None
                else PasswordVisualTransformation(),
                trailingIcon = {
                    Image(
                        painter = painterResource(R.drawable.ojo),
                        contentDescription = "Mostrar u ocultar contraseña",
                        modifier = Modifier
                            .size(48.dp)
                            .clickable { verContrasena = !verContrasena }
                            .padding(12.dp)
                    )
                },
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(7.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = { },
                modifier = Modifier
                    .width(220.dp)
                    .height(50.dp)
                    .padding(7.dp)
            ) {
                Text("Iniciar sesión")
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun FondoCarruselPreview() {
    FondoCarrusel(
        listOf(
            R.drawable.coche1,
            R.drawable.coche2,
            R.drawable.coche3,
            R.drawable.coche4
        )
    )
    Login(modifier = Modifier)
}
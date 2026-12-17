package com.lucfermar.ra2.up7.practica1

import androidx.compose.foundation.layout.RowScope
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState

@Composable
fun UniNavigationBar(navController: NavController) {
    val itemList = listOf(
        UniNavItem("Inicio", Icons.Default.Home),
        UniNavItem("Eventos", Icons.Default.DateRange),
        UniNavItem("Perfil", Icons.Default.Person)
    )

    val entradaActual by navController.currentBackStackEntryAsState()
    val rutaActual = entradaActual?.destination?.route

    NavigationBar {
        itemList.forEach { item ->
            UniItem(item, isSelected = item.nombre == rutaActual) {
                navController.navigate(item.nombre) {
                    popUpTo(navController.graph.startDestinationId)
                    launchSingleTop = true
                }
            }
        }
    }
}

@Composable
fun RowScope.UniItem(navItem: UniNavItem, isSelected: Boolean, onItemClick: () -> Unit) {
    NavigationBarItem(
        selected = isSelected,
        onClick = { onItemClick() },
        icon = { Icon(navItem.icono, contentDescription = navItem.nombre) },
        label = { Text(navItem.nombre) }
    )
}
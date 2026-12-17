package com.lucfermar.ra2.up7.practica1

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.DrawerState
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

@Composable
fun UniDrawer(drawerState: DrawerState, content: @Composable () -> Unit) {
    val scope = rememberCoroutineScope()
    val misItems = listOf(
        UniDrawerItem("Ajustes", Icons.Default.Settings),
        UniDrawerItem("Cerrar sesión", Icons.Default.ExitToApp)
    )
    var selectedIndex by remember { mutableIntStateOf(0) }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Spacer(Modifier.height(30.dp))
                misItems.forEachIndexed { index, item ->
                    NavigationDrawerItem(
                        label = { Text(item.titulo) },
                        selected = index == selectedIndex,
                        onClick = {
                            selectedIndex = index
                            scope.launch { drawerState.close() }
                        },
                        icon = { Icon(item.icono, contentDescription = null) }
                    )
                }
            }
        }
    ) {
        content()
    }
}
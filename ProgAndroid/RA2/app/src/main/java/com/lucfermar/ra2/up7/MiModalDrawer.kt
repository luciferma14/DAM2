package com.lucfermar.ra2.up7

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Badge
import androidx.compose.material3.DrawerState
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.lucfermar.ra2.up7.model.DrawerItem

@Composable
fun MiModalDrawer(drawerState: DrawerState, content:@Composable () -> Unit) {
    val scope = rememberCoroutineScope()
    val misItems: List<DrawerItem> = listOf(
        DrawerItem(titulo = "Home", icono = Icons.Default.Home, notificacion = 1),
        DrawerItem(titulo = "Favorito", icono = Icons.Default.Favorite,
            notificacion = 9),
        DrawerItem(titulo = "Llamar", icono = Icons.Default.Call, notificacion =
            3),
        DrawerItem(titulo = "Editar", icono = Icons.Default.Create, notificacion =
            11),
        DrawerItem(titulo = "Cerrar", icono = Icons.Default.Close, notificacion =
            5)
    )
    var selectedIndex by remember{ mutableIntStateOf(0)}
    //Contenedor del Navigation:
    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                drawerShape = RoundedCornerShape(topEndPercent= 20,
                    bottomEndPercent = 20),
                drawerContentColor = Color.Red,
                drawerContainerColor = Color.LightGray,
                drawerTonalElevation = 10.dp
            ) {
                Spacer(Modifier.height(30.dp))
                misItems.forEachIndexed { index, drawerItem ->
                    NavigationDrawerItem(
                        label = { Text(drawerItem.titulo) },
                        selected = selectedIndex == index,
                        onClick = { selectedIndex = index },
                        icon = { Icon(imageVector = drawerItem.icono,
                            contentDescription = null) },
                        badge = {
                            if(drawerItem.notificacion>0) {
                                Badge (
                                    containerColor = if (selectedIndex ==
                                        index) Color.LightGray else Color.Blue,
                                    contentColor = if (selectedIndex == index)
                                        Color.Blue else Color.LightGray
                                )
                                {
                                    Text(drawerItem.notificacion.toString())
                                }
                            }
                        },
                        shape = RoundedCornerShape(20),
                        colors = NavigationDrawerItemDefaults.colors(
                            selectedContainerColor = Color.Gray,
                            selectedIconColor = Color.White,
                            selectedTextColor = Color.White,
                            selectedBadgeColor = Color.DarkGray,
                            unselectedContainerColor = Color.White,
                            unselectedTextColor = Color.Blue,
                            unselectedBadgeColor = Color.LightGray,
                            unselectedIconColor = Color.Blue
                        )
                    )
                }
            }
        },
        scrimColor = Color.Blue.copy(alpha = 0.6f)
    ){
        //Codificación de la vista:
        content()
    }
}
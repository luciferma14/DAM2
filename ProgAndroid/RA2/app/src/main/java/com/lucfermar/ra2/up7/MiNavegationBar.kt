package com.lucfermar.ra2.up7

import androidx.compose.foundation.layout.RowScope
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.lucfermar.ra2.up7.model.NavItem

@Composable
fun MiNavigationBar(modifier: Modifier = Modifier) {
    val itemList = listOf(
        NavItem("Home", Icons.Default.Home),
        NavItem("Favorite", Icons.Default.Favorite),
        NavItem("Profile", Icons.Default.Person),
    )
    var selectedIndex by remember {mutableIntStateOf(0)}
    NavigationBar(
        containerColor = Color.Gray,
        tonalElevation = 10.dp
    ){
        itemList.forEachIndexed {index, item->
            lucfermarItem(item, isSelected = index == selectedIndex){
                selectedIndex = index
            }
        }
    }
}

@Composable
fun NavItem(x0: String, x1: ImageVector) {
    TODO("Not yet implemented")
}

@Composable
fun RowScope.lucfermarItem(navItem: NavItem, isSelected:Boolean, onItemClick: () ->
Unit){
    NavigationBarItem(
        selected = isSelected,
        onClick = {onItemClick()},
        icon = {
            Icon(
                navItem.icono,
                contentDescription = ""
            )
        },
        label = { Text(navItem.nombre) },
            alwaysShowLabel = true,
            colors = NavigationBarItemDefaults.colors(
            selectedIconColor = Color.Red,
            selectedTextColor = Color.Red,
            indicatorColor = Color.White,
            unselectedIconColor = Color.White,
            unselectedTextColor = Color.White,
            disabledIconColor = Color.Gray,
            disabledTextColor = Color.Gray
        )
    )
}
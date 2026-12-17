
package com.lucfermar.ra2.up7

import androidx.compose.foundation.clickable
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import com.lucfermar.ra2.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MiTopAppBar(
    modifier: Modifier = Modifier,
    onNavigationClick: () -> Unit
) {
    TopAppBar(
        modifier = modifier,
        title = { Text("Mi App") },
        navigationIcon = {
            Icon(
                painter = painterResource(R.drawable.outline_dehaze_24),
                contentDescription = null,
                modifier = Modifier.clickable {
                    onNavigationClick()
                }
            )
        },
        actions = {
            Icon(
                painter = painterResource(R.drawable.outline_info_24),
                contentDescription = null
            )
            Icon(
                painter = painterResource(R.drawable.outline_info_24),
                contentDescription = null,
                tint = Color.White
            )
            Icon(
                painter = painterResource(R.drawable.outline_info_24),
                contentDescription = null
            )
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.Gray,
            titleContentColor = Color.White,
            navigationIconContentColor = Color.White,
            actionIconContentColor = Color.White,
            scrolledContainerColor = Color.Black
        )
    )
}

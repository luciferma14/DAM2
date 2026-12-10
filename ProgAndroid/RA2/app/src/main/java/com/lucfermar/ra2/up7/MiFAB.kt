package com.lucfermar.ra2.up7

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.lucfermar.ra2.R

@Preview
@Composable
fun MiFAB(modifier: Modifier = Modifier, showCombat:()-> Unit = {}) {
    FloatingActionButton(
        onClick = {showCombat()},
        shape = RoundedCornerShape(15),
        contentColor = Color.White,
        containerColor = Color.Red,
        elevation = FloatingActionButtonDefaults.elevation(defaultElevation =
            12.dp)
    ) {
        Icon(painter = painterResource(R.drawable.outline_info_24),
            contentDescription = null)
    }
}
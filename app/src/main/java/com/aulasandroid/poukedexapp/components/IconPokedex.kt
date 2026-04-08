package com.aulasandroid.poukedexapp.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.aulasandroid.poukedexapp.R

@Composable
fun IconPokedex(size: Dp) {
    Image(
        painter = painterResource(R.drawable.pokeball_icon),
        contentDescription = "pokeball icon",
        modifier = Modifier.size(size)
    )
}
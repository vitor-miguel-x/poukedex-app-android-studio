package com.aulasandroid.poukedexapp.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aulasandroid.poukedexapp.R

@Composable
fun InputPokedex() {
    OutlinedTextField(
        value = "",
        onValueChange = {},
        modifier = Modifier.fillMaxWidth().padding(15.dp),
        textStyle = TextStyle(
            fontSize = 15.sp,
            textAlign = TextAlign.Start,
        ),
        placeholder = {
            Text(
                text = "Nome ou ID",
                fontSize = 15.sp,
                textAlign = TextAlign.Start
            )
        },
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Color(132, 132, 132),
            unfocusedBorderColor = Color(132, 132, 132),
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
        ),
        shape = RoundedCornerShape(15.dp),
        trailingIcon = {
            OutlinedButton(
                onClick = {},
                border = null
            ) {
                Image(
                    painter = painterResource(R.drawable.baseline_search_24),
                    contentDescription = "Search icon",
                    modifier = Modifier.size(25.dp)
                )
            }
        }
    )
}
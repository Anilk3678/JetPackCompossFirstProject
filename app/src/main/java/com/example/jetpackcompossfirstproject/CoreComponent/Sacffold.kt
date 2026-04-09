package com.example.jetpackcompossfirstproject.CoreComponent

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview(showSystemUi = true)
@Composable

fun MyScafflod(){

    var UserName by remember{ mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxWidth()
            .padding(top = 90.dp, start = 15.dp, end = 15.dp).
        background(color = Color.Blue),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        TextField(
            value=UserName,
            onValueChange ={UserName = it},
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("User Name Please") },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Build,
                    contentDescription = "Build",
                    tint = Color.Red

                )
            },
            trailingIcon = {
                Icon(
                    imageVector = Icons.Default.Lock,
                    contentDescription = "Lock Image",
                    tint = Color.Green,
                    modifier = Modifier.padding(end = 120.dp)
                )
            }

        )

    }



}
package com.example.jetpackcompossfirstproject.Fundamental_Chapter

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview(showSystemUi = true)
@Composable
 fun RowArrangemnet () {

    Row(
        modifier = Modifier.fillMaxSize(),
        horizontalArrangement= Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("Item1", fontSize = 20.sp)

        Spacer(Modifier.width(10.dp))

        Text("Item2",fontSize = 20.sp)

        Spacer(Modifier.width(10.dp))

        Text("Item3",fontSize = 20.sp)
    }

}
package com.example.jetpackcompossfirstproject.StateManagmentComponenet

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun UsingbyStateManagment (){

    var count by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("My Count : ${count}",
            style = MaterialTheme.typography.titleLarge,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold)

        Spacer(Modifier.height(20.dp))
        Row(
        ) {
            Button(
                onClick = {count++}
            ) {
                Text("Increase")

            }
            Spacer(Modifier.width(20.dp))

            Button(
                onClick = {count--}
            ) {
                Text("Decrease")
            }
        }


    }




}
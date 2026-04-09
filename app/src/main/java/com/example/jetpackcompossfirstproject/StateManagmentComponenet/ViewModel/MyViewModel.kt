package com.example.jetpackcompossfirstproject.StateManagmentComponenet.ViewModel

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun MyViewModel (viewModel: CounterViewModel){



    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center

    ) {
        Text("My value : ${viewModel.count}", fontSize = 30.sp)

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = {viewModel.Increment()}
        ) {
            Text("Increse")
        }
        Button(
            onClick = {viewModel.Decrement()}
        ) {Text("Decrese") }

        }
    }






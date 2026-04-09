package com.example.jetpackcompossfirstproject.StateManagmentComponenet

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ParentStateFunction (){

    var count by rememberSaveable { mutableStateOf(0) }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        FirstChildStateFunction(
            count,
            increment = {count++},
            decrement = {count--}
        )
        SecondChildStateFunction(
            count,
            increment = {count++},
            decrement = {count--}
        )
    }

}
@Composable
fun FirstChildStateFunction (
    count:Int,
    increment : () -> Unit,
    decrement : () -> Unit
){
    Text("First Child Count : $count", fontSize = 26.sp)
    Spacer(Modifier.height(20.dp))

    Button(
        onClick = {increment()},
        modifier = Modifier.width(160.dp).height(60.dp),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Blue,
            contentColor = Color.White
        )
    ) {
        Text("Increse")
    }
Spacer(Modifier.height(10.dp))
    Button(
        onClick = {decrement()},
        modifier = Modifier.width(160.dp).height(60.dp),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Blue,
            contentColor = Color.White
        )
    ) {
        Text("Decrese")
    }

}
@Composable
fun SecondChildStateFunction (
    count:Int,
    increment : () -> Unit,
    decrement : () -> Unit
){
    Box(modifier = Modifier.fillMaxWidth(),contentAlignment = Alignment.Center) {


        Card(
            modifier = Modifier.fillMaxWidth().size(200.dp)
        ) {
            Text("Second Child Count : $count", fontSize = 26.sp)
            Spacer(Modifier.height(20.dp))

            Button(
                onClick = { increment() },
                modifier = Modifier.width(160.dp).height(60.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Blue,
                    contentColor = Color.White
                )
            ) {
                Text("Increse")
            }
            Spacer(Modifier.height(10.dp))
            Button(
                onClick = { decrement() },
                modifier = Modifier.width(160.dp).height(60.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Blue,
                    contentColor = Color.White
                )
            ) {
                Text("Decrese")
            }

        }
    }
}


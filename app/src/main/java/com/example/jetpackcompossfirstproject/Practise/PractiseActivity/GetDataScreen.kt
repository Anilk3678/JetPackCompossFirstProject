package com.example.jetpackcompossfirstproject.Practise.PractiseActivity

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.fitInside
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Text
import androidx.compose.material.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetpackcompossfirstproject.R

@Preview(showSystemUi = true, showBackground = true)
@Composable
fun GetDataScreen(/*onSubmit : (UserDetails) -> Unit*/) {
 // For Color Add
    val lightWhite = Color(0xFFCECBCB)
    val MyOrange = Color(0xFFFF6D00)
    val DarkRed = Color(0xFF6d1a36)
    val LightBrown = Color(0xFFC67C4E)
    val DarkYellow = Color(0xFFFF6D00)

    val rainbowBrush = Brush.linearGradient(
        colors = listOf(
            Color.Red,
            Color.Black,
            Color.Yellow,
            Color.Green,
            Color.Blue,
            MyOrange,
            DarkRed,
            LightBrown,
            DarkYellow
        )
    )

    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var image by remember { mutableStateOf ("") }

    Column (
        modifier = Modifier.fillMaxSize().background(lightWhite),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){

            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Name") },
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.border(
                    width = 2.dp,
                    brush = rainbowBrush,
                    shape = RoundedCornerShape(10.dp)
                )



            )

        OutlinedTextField(
            value = email,
            onValueChange = {email=it},
            label = {Text("Email")}
        )
        OutlinedTextField(
            value = phone,
            onValueChange = {phone=it},
            label = {Text("Phone")}
        )
        OutlinedTextField(
            value = address,
            onValueChange = {address=it},
            label = {Text("Address")}
        )
        Spacer(Modifier.height(10.dp))

        Box(
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
                .background(Color.LightGray),
            contentAlignment = Alignment.Center

        ){
            Image(
                painter = painterResource(R.drawable.myphoto),
                contentDescription = null,
                modifier = Modifier.size(120.dp)
            )





        }

        Spacer(Modifier.height(10.dp))
        Button(
            onClick = {
                val userData = UserDetails(
                    name,
                    email,
                    phone,
                    address,
                    R.drawable.myphoto
                )
               // onSubmit(userData)
            },
            modifier = Modifier.fillMaxWidth().padding(16.dp)
        ) {
            Text("Send", fontSize = 20.sp)
        }


    }







}
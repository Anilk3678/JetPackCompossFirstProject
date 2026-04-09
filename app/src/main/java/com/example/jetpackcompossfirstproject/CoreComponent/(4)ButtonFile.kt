package com.example.jetpackcompossfirstproject.CoreComponent

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview(showSystemUi = true)
@Composable
fun DemoButton(){

    Column(
        modifier = Modifier.fillMaxSize().background(Color.White),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Button(
            onClick = {},
            enabled = true,
            modifier = Modifier.fillMaxWidth()
                .padding(30.dp).size(56.dp),
                shape = RoundedCornerShape(15.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Blue,
                contentColor = Color.Red
            )

        ){
            Icon(
                imageVector = Icons.Default.AccountCircle,
                contentDescription = null
            )
            Spacer(Modifier.width(20.dp))
            Text("Simple Button",
                color = Color.White,
                fontSize = 26.sp,
                fontWeight = FontWeight.SemiBold,
            )

        }
        OutlinedButton(
            onClick = {},
            enabled = true,
            modifier = Modifier.fillMaxWidth()
                .padding(start = 30.dp , end = 30.dp).size(56.dp),
            shape = RoundedCornerShape(15.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = Color.Transparent,
            ),
            border = BorderStroke(2.dp, Color.Red),

        ) {
            Text("Outlined Button",
                color = Color.Black,
                fontSize = 26.sp,
            )

        }
        TextButton(
            onClick = {},
            enabled = true,
            modifier = Modifier.fillMaxWidth()
                .padding(start = 30.dp , end = 30.dp).size(56.dp),
        ) {
            Text(
                "Text Button",
                color = Color.Black,
                fontSize = 26.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
        IconButton(
            onClick = {},
            enabled = true,
            modifier = Modifier.fillMaxWidth(),


        ) {
            Icon(Icons.Default.Favorite,
                contentDescription = "Favorite Icon",
                tint = Color.Red
            )
        }



    }





}
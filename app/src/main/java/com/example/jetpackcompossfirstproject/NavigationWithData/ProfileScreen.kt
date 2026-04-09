package com.example.jetpackcompossfirstproject.NavigationWithData

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.Navigator


@Composable
fun ProfileScreen(
    userName: String,
    email: String,
    password: String,
    mobileNo: String,
    navController: NavHostController
) {
    val PurpleGrey40 = Color(0xFF625b71)
    val bursh =
        listOf(
            Color(0xFFffd7d7.toInt()),
            Color(0xFFffe9d6.toInt()),
            Color(0xFFfffbd0.toInt()),
            Color(0xFFe3ffd9.toInt()),
            Color(0xFFd0fff8.toInt())
        )

   Scaffold()
   {innerPadding->
       Column(
           modifier = Modifier.fillMaxSize().padding(innerPadding)
               .background(PurpleGrey40),

           ) {
           Text("Welcome to Profile Screen",
               textAlign = TextAlign.Center,
               modifier = Modifier.padding(top = 60.dp),
               fontWeight = FontWeight.Bold,
               fontSize = 36.sp,
               color = Color.White,
               style = TextStyle(shadow = Shadow(color = Color.Yellow, blurRadius = 5f)),
           )
           Spacer(Modifier.height(20.dp))
           Text("User Name :- $userName"
                , modifier = Modifier.padding(horizontal = 20.dp),
               fontWeight = FontWeight.Bold,
               fontSize = 20.sp,
               color = Color.White,
           )
           Spacer(Modifier.height(20.dp))
           Text("Email :- $email"
               , modifier = Modifier.padding(horizontal = 20.dp),
               fontWeight = FontWeight.Bold,
               fontSize = 20.sp,
               color = Color.White,
           )
           Spacer(Modifier.height(20.dp))
           Text("Password :- $password"
               , modifier = Modifier.padding(horizontal = 20.dp),
               fontWeight = FontWeight.Bold,
               fontSize = 20.sp,
               color = Color.White,
           )
           Spacer(Modifier.height(20.dp))
           Text("Mobile No :- $mobileNo"
               , modifier = Modifier.padding(horizontal = 20.dp),
               fontWeight = FontWeight.Bold,
               fontSize = 20.sp,
               color = Color.White,
           )

           Button(
               onClick = {navController.navigate(RoutesPara.Login)}
           ) { 
               Text("Go back to Login")
           }

       }

   }


}

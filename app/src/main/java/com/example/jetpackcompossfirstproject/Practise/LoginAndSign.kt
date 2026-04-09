package com.example.jetpackcompossfirstproject.Practise

import android.R
import android.annotation.SuppressLint
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@SuppressLint("SuspiciousIndentation")
@Preview(showSystemUi = true, showBackground = true)
@Composable
fun SignUpScreen(){
    var UserName by rememberSaveable{ mutableStateOf("") }
    var Password by rememberSaveable{ mutableStateOf("") }
    var Email by rememberSaveable{ mutableStateOf("") }
    var ConfirmPassword by rememberSaveable{ mutableStateOf("") }

    var context= LocalContext.current // For Toast




        Icon(
            imageVector = Icons.Default.ArrowBack,
            contentDescription = "Back",
            modifier = Modifier.padding(top = 50.dp, start = 15.dp),
            tint = Color.Blue,

        )
    Column(
        modifier = Modifier.fillMaxSize().padding(top = 90.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top


    ){
        Text("SignUp",
            color = Color.Black,
            fontSize = 30.sp,
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.SemiBold,
            style = TextStyle(
                shadow = Shadow(color = Color.Blue, blurRadius = 4f)
            )
        )

        Spacer(modifier = Modifier.padding(15.dp))

        Column(
            modifier = Modifier.fillMaxSize()
                .padding(start = 15.dp, end = 15.dp),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.Top

        ) {
            Text("User Name",
                color = Color.Black,
                fontWeight = FontWeight.SemiBold,
                fontFamily = FontFamily.Serif,
                fontSize = 14.sp,
            )

            Spacer(modifier = Modifier.padding(5.dp))

            TextField(
                value = UserName,
                onValueChange = { UserName = it },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                placeholder = {Text("Enter your name")},
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "Person",
                        tint = Color.DarkGray
                    )
                },
                colors = TextFieldDefaults.colors(
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Blue,
                )

            )
            Spacer(modifier = Modifier.padding(8.dp))

            Text( "Email",
                color = Color.Black,
                fontWeight = FontWeight.SemiBold,
                fontFamily = FontFamily.Serif,
                fontSize = 14.sp,
            )
            Spacer(modifier = Modifier.padding(5.dp))

            TextField(
                value = Email,
                onValueChange = { Email = it },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                placeholder = {Text("Enter your Email")},
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Email,
                        contentDescription = "Email",
                        tint = Color.DarkGray
                    )
                },
                colors = TextFieldDefaults.colors(
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Blue,
                )

            )

            Spacer(modifier = Modifier.padding(8.dp))

            Text( "Password",
                color = Color.Black,
                fontWeight = FontWeight.SemiBold,
                fontFamily = FontFamily.Serif,
                fontSize = 14.sp,
            )
            Spacer(modifier = Modifier.padding(5.dp))

            TextField(
                value = Password,
                onValueChange = { Password = it },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                placeholder = {Text("Enter your password")},
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Lock,
                        contentDescription = "lock",
                        tint = Color.DarkGray
                    )
                },
                colors = TextFieldDefaults.colors(
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Blue,
                ),
                visualTransformation = PasswordVisualTransformation()


            )
            Spacer(modifier = Modifier.padding(8.dp))

            Text( "Confirm Password",
                color = Color.Black,
                fontWeight = FontWeight.SemiBold,
                fontFamily = FontFamily.Serif,
                fontSize = 14.sp,
            )
            Spacer(modifier = Modifier.padding(5.dp))

            TextField(
                value = ConfirmPassword,
                onValueChange = { ConfirmPassword = it },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                placeholder = {Text("Confirm your password")},
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Lock,
                        contentDescription = "Confirm Lock",
                        tint = Color.DarkGray
                    )
                },
                colors = TextFieldDefaults.colors(
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Blue,
                )

            )
            Spacer(modifier = Modifier.padding(10.dp))
        }

    }
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Bottom

    ) {
        Button(
            onClick = { Toast.makeText(context,"Sign Up Sucessfully", Toast.LENGTH_SHORT).show() },
            modifier = Modifier.fillMaxWidth()
                .padding(top = 260.dp).size(65.dp),
            shape = RectangleShape,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Blue,
                contentColor = Color.Red
            )
        ) {
            Text("Sign Up",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = FontFamily.Serif)
        }
    }

















}















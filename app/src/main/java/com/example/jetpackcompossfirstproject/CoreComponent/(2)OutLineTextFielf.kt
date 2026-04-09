package com.example.jetpackcompossfirstproject.CoreComponent

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// ye code abi problem de raha hai ese raat me dekhna hai
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun EditText() {
    val MyOrange = Color(0xFFFF6D00)
    val DarkRed = Color(0xFF6d1a36)
    val LightBrown = Color(0xFFC67C4E)
    val DarkYellow = Color(0xFFFF6D00)
    val lightWhite = Color(0xFFCECBCB)
    var text by rememberSaveable() { mutableStateOf("") }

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


    Box(modifier = Modifier.fillMaxSize().background(lightWhite), contentAlignment = Alignment.Center)
    {
        OutlinedTextField(    // For Edit Text
            value= text,   // jo text yha pe likha hai wo upar jo humne text name ka verible banya hai wha se le ke aye hai
            onValueChange = {
                text = it
            },
            modifier = Modifier
                .fillMaxWidth()
                .border(
                    width = 2.dp,
                    brush = rainbowBrush,
                    shape = RoundedCornerShape(8.dp)
                )

        )




    }


 }
//@Preview(showSystemUi = true)
//@Composable
//fun LoginPage() {
//    var UserName by rememberSaveable {
//        mutableStateOf("")
//    }
//    var Email by rememberSaveable {
//        mutableStateOf("")
//    }
//    var Password by rememberSaveable {
//        mutableStateOf("")
//    }
//    Column(
//        modifier = Modifier.fillMaxSize().background(color = Color.White).padding(vertical = 150.dp),
//        horizontalAlignment = Alignment.CenterHorizontally,
//        verticalArrangement = Arrangement.Top,
//
//
//    ) {
//        Text("Welcom to Login",
//            fontSize = 30.sp,
//            color = Color.Red,
//            fontWeight = FontWeight.Bold,
//            fontFamily = FontFamily.SansSerif
//        )
//
//        Spacer(modifier = Modifier.padding(10.dp))
//
//        OutlinedTextField(
//            value = UserName,
//            onValueChange = {
//                UserName = it
//            }, modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp).height(50.dp),
//            label = {Text("User Name", color=Color.Blue)},
//            singleLine = true,
//            leadingIcon = {
//                Icon(
//                    imageVector = Icons.Default.Person,
//                   contentDescription = "Person"
//                   )
//            }
//            // Password ko star(*) pattern me dikane ka method
////            visualTransformation = PasswordVisualTransformation(),
////            keyboardOptions=KeyboardOptions(
////                keyboardType = KeyboardType.Password
////            )
//        )
//
//        Spacer(modifier = Modifier.padding(10.dp))
//
//        OutlinedTextField(
//            value=Email,
//            onValueChange={
//                Email=it
//            },
//            modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp).height(50.dp),
//            label = {Text("Email", color = Color.Blue)},
//            singleLine = true,
//            leadingIcon = {
//                Icon(
//                    imageVector = Icons.Default.Email,
//                    contentDescription = "Email"
//                    )
//            }
//        )
//
//        Spacer(modifier = Modifier.padding(10.dp))
//
//        OutlinedTextField(
//            value = Password,
//            onValueChange ={Password = it},
//            modifier = Modifier.fillMaxWidth()
//                .padding(horizontal = 10.dp)
//                .height(50.dp),
//            label = {Text("Password", color = Color.Blue)},
//            singleLine = true,
//            leadingIcon = {
//                Icon(
//                    imageVector = Icons.Default.Lock,
//                    contentDescription = "Password"
//                )
//            }
//
//
//        )
//
//        Button(
//            onClick = { },
//            modifier = Modifier.fillMaxWidth()
//                .padding(horizontal = 24.dp)
//        ) { }
//
//
//    }

    
//}





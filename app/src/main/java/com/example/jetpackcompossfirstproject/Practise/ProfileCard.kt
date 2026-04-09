package com.example.jetpackcompossfirstproject.Practise

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CardElevation
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetpackcompossfirstproject.R

@Preview(showSystemUi = true)
@Composable

fun ProfileCardScreen(){

    val rainBowColor = remember { // For Image Boarder ko color dene ke liye
        Brush.sweepGradient(
            listOf(
                Color.Red,
                Color.Blue,
                Color.Yellow,
                Color.Cyan,
                Color.Green,
                Color.Magenta,
                Color.DarkGray,
                Color.Black,

                )

        )
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Card(
            modifier = Modifier
                .height(600.dp)
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White,
                contentColor = Color.Black
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 16.dp
            ),
            border = BorderStroke(
                width = 2.dp,
                rainBowColor,
            ),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(start = 15.dp, top = 15.dp, end = 15.dp),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(R.drawable.myphoto),
                    contentDescription= "Sample Image",
                    modifier = Modifier
                        .size(110.dp)
                        .clip(CircleShape)
                        .border(2.dp,rainBowColor,CircleShape),
                    contentScale = ContentScale.Crop,
                    // image ko saturation karne ke liye
//            colorFilter = ColorFilter.colorMatrix(ColorMatrix().apply {
//                setToSaturation(0f)
//            })
                )
                Column(
                    modifier = Modifier.padding(bottom = 25.dp, start = 15.dp, top = 5.dp),
                    horizontalAlignment = Alignment.Start,
                    verticalArrangement = Arrangement.Top
                ) {
                    Text("Anil Kumar", color = Color.Black,
                        fontSize = 32.sp,
                        fontWeight = FontWeight.SemiBold,
                        fontFamily = FontFamily.Serif,
                        style = TextStyle(
                            shadow = Shadow(color = Color.Red, blurRadius = 2f)
                        )

                    )
                    Text("Android Developer", color = Color.Black,
                        fontSize = 20.sp,
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Thin,
                        modifier = Modifier.padding(top = 5.dp)
                    )

                }



            }

            Column(
                modifier = Modifier.fillMaxWidth().padding(start = 15.dp, top = 15.dp, end = 5.dp),
            ) {
                Text("Android Developer with 6+ years experience building production" +
                        " apps using Jetpack Compose, ML, and Firebase. " +
                        "Passionate about UX and performant code",
                    color = Color.Black,
                    fontSize = 16.sp,
                    fontFamily = FontFamily.Serif,
                )
            }



        }

    }


}
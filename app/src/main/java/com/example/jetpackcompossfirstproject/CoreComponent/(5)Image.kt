package com.example.jetpackcompossfirstproject.CoreComponent

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.jetpackcompossfirstproject.R

@Preview(showSystemUi = true)
@Composable

fun SampleImage(){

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
        modifier = Modifier.fillMaxSize().padding(top = 100.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Image(
            painter = painterResource(R.drawable.download),
            contentDescription= "Sample Image",
            modifier = Modifier
                .size(200.dp)
                .clip(CircleShape)
                .border(2.dp,rainBowColor,CircleShape),
            contentScale = ContentScale.Crop,
            // image ko saturation karne ke liye
//            colorFilter = ColorFilter.colorMatrix(ColorMatrix().apply {
//                setToSaturation(0f)
//            })
        )

    }






}

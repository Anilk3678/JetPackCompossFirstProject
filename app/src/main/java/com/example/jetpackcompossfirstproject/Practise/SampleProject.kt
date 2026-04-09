package com.example.jetpackcompossfirstproject.Practise

import androidx.compose.animation.scaleIn
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.jetpackcompossfirstproject.R


@Preview(showSystemUi = true)
@Composable
fun SampleProjectScreen(){

    Image(
        painter = painterResource(id = R.drawable.realimagebackground),
        contentDescription = "Music Image",
        modifier = Modifier.fillMaxSize(),
        contentScale = ContentScale.Crop



    )





}
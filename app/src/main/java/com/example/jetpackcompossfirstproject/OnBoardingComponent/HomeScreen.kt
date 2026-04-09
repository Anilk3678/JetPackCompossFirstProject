package com.example.jetpackcompossfirstproject.OnBoardingComponent

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun HomeScreenOnboarding () {

    var showOnboarding by remember { mutableStateOf(true) }
    if(showOnboarding){
        OnBoardingPageScreen{
            showOnboarding=false
        }

    }else{
        Box(
            modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center
        ){
            Text("Home Screen")
        }
    }



}
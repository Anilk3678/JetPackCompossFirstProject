package com.example.jetpackcompossfirstproject.OnBoardingComponent

import androidx.annotation.DrawableRes
import com.example.jetpackcompossfirstproject.R

enum class OnboardingPageItem(
    val title: String,
    val description: String,
   @DrawableRes val image : Int

    // First hume Ek data class create karni pade ge


){
    Page1(
        image = R.drawable.airpods,
        description = "Welcome to page 1",
        title = "Apple AirPods ",

    ),
    Page2(
        image = R.drawable.appleiphone,
        description = "Welcome to page 2",
        title = "Welcome to AppleIphone",

        ),
    Page3(
        image = R.drawable.tshirt,
        description = "Welcome to page 3",
        title = "Welcome to T-shirt"

        )
}


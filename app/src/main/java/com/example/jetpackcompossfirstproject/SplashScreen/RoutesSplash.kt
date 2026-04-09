package com.example.jetpackcompossfirstproject.SplashScreen

import kotlinx.serialization.Serializable

@Serializable
sealed class RoutesSplash {

    @Serializable
    object Splash : RoutesSplash()

    @Serializable
    object OnBoarding : RoutesSplash()
}
package com.example.jetpackcompossfirstproject.NavigationWithData

import kotlinx.serialization.Serializable

@Serializable
sealed class RoutesPara {

    @Serializable
    object Login : RoutesPara() //-> then create object when we go to one screen from second screen
    @Serializable
    object RealLazyApp : RoutesPara()

    @Serializable
    data class Profile(val Name: String, val Email : String, val Password : String, val MobileNo : String) : RoutesPara()
    //-> Data class hum tab create karte hai jab hume kisi data ko second screen pe data ko pass karte hai

}



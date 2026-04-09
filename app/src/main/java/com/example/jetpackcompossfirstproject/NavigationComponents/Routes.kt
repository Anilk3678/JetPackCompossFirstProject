package com.example.jetpackcompossfirstproject.NavigationComponents

import kotlinx.serialization.Serializable

@Serializable   // -> @Serializable ki annotaion add karna must hai nhi to app crash hoga
sealed class Routes {
    @Serializable
    object Home : Routes()
    @Serializable
    object Second : Routes()
}
package com.example.jetpackcompossfirstproject.NavigationComponents.NavigationDrawer

import com.example.jetpackcompossfirstproject.NavigationComponents.Routes
import kotlinx.serialization.Serializable

@Serializable
sealed class NavigationDrwaerRoutes {

    @Serializable
    object SideNavigation: NavigationDrwaerRoutes()
}
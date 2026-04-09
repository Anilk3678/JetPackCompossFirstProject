package com.example.jetpackcompossfirstproject.NavigationComponents

import androidx.compose.runtime.Composable
import androidx.compose.runtime.internal.composableLambda
import androidx.navigation.NavGraph
import androidx.navigation.NavHost
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun NavGraph (){

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.Home
    ){
        composable < Routes.Home>{
            HomeScreen(navController)
        }
        composable<Routes.Second >{
            SecondScreen(navController)

        }
    }



}
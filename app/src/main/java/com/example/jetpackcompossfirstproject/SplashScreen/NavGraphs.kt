package com.example.jetpackcompossfirstproject.SplashScreen

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun NavGraphSplash(){
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = RoutesSplash.Splash
    ){
        composable < RoutesSplash.Splash >{
            MySplashScreen(navController)
        }
        composable<RoutesSplash.OnBoarding > {
            OnBoardingScreen()

        }
    }


}
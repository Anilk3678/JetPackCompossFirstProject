package com.example.jetpackcompossfirstproject.NavigationWithData

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute

@Composable
fun NavGraphPara (){

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = RoutesPara.Login

    ){
        composable<RoutesPara.Login> { //-> jab hum apna aap ko open kare tab app first screen kon si show kare ga uske liye hota hai ye
            LoginScreen(navController)
        }
        composable<RoutesPara.Profile> { backStackEntry ->
            val args= backStackEntry.toRoute<RoutesPara.Profile>()
            ProfileScreen(args.Name, args.Email, args.Password, args.MobileNo,navController)
        }

    }
}
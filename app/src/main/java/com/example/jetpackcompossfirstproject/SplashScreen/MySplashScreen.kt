package com.example.jetpackcompossfirstproject.SplashScreen

import android.view.animation.OvershootInterpolator
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource

import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.jetpackcompossfirstproject.R
import kotlinx.coroutines.time.delay

//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MySplashScreen(navController: NavController) {

   

    //For Animated Splash Screen start
    val scale= remember{ Animatable(0f) }

    LaunchedEffect(key1 = true){
        scale.animateTo(
            targetValue = 0.6f,
            animationSpec = tween(
                durationMillis = 800,
                easing = {
                    OvershootInterpolator(4f).getInterpolation(it)
                }
            )
        )
        kotlinx.coroutines.delay(3000)
        navController.navigate(RoutesSplash.OnBoarding){
            popUpTo(RoutesSplash.Splash){
                inclusive=true
            }
        }

    }  // End Animated Splash Screen code


    Column(
        modifier = Modifier.fillMaxSize()
            .background(if (isSystemInDarkTheme()) Color.Gray else Color.White),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center
        ){
            Image(
                painter = painterResource(R.drawable.healthbackgorund),
                contentDescription = null,
                modifier = Modifier.fillMaxSize()
            )
            Image(
                painter = painterResource(R.drawable.healthcarelogo),
                contentDescription= "Sample Image",
                modifier = Modifier.width(184.dp).height(200.dp)

            )

            Box(modifier = Modifier.fillMaxSize().padding(50.dp),
                contentAlignment = Alignment.BottomCenter
            ){
                CircularProgressIndicator(
                    modifier = Modifier.size(40.dp),
                    strokeWidth = 5.dp,
                    color = Color.Yellow
                )
            }




        }









    }

}
package com.example.jetpackcompossfirstproject.ActivityLifeCycle

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.Text
import androidx.compose.material.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner


@Composable
fun ExmpleForActivity () {

    val localLifecycleowner = LocalLifecycleOwner.current

    // LifeCycle Observer(DisposableEffect ek Composable ka Side Effect hota hai )
    // DispoableEffect run time pe kaam karta hai
    DisposableEffect(localLifecycleowner) {
        val observer = LifecycleEventObserver {_,event ->
            when(event){
                Lifecycle.Event.ON_START -> Log.d("Activity", "ExampleScreen: ON_START")
                Lifecycle.Event.ON_RESUME -> Log.d("Activity","ExampleScreen: ON_RESUME")
                Lifecycle.Event.ON_PAUSE -> Log.d("Activity","ExampleScreen: ON_PAUSE")
                Lifecycle.Event.ON_STOP -> Log.d("Activity","ExampleScreen: ON_STOP")
                Lifecycle.Event.ON_DESTROY -> Log.d("Activity","ExampleScreen: ON_DESTROY")
                Lifecycle.Event.ON_CREATE -> Log.d("Activity","ExampleScreen : ON_CREATE")
                Lifecycle.Event.ON_ANY -> Log.d("Activity","ExampleScreen: ON_ANY")
                else -> {}
            }
        }
        localLifecycleowner.lifecycle.addObserver(observer)
        onDispose {
            localLifecycleowner.lifecycle.removeObserver(observer)
        }
    }

    Column(modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Example For Activity")
    }

}
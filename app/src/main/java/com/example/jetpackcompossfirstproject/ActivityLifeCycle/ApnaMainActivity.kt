package com.example.jetpackcompossfirstproject.ActivityLifeCycle

import android.media.MediaDrm
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Text
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.LifecycleObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.request.Disposable


class ApnaMainActivity : ComponentActivity() {

    // Ya hume kuch Method Declare or override karna pade ga

    // Sabse Phele hum oncreate() method ko override kare ge


    override fun onCreate(savedInstanceState: Bundle?){
        super.onCreate(savedInstanceState)
        Log.d("Activity", "onCreate:  called")
        setContent {
          //MyScreen()
            ExmpleForActivity()



        }

    }

    // For onStart()
    override fun onStart() {
        super.onStart()
        Log.d("Activity", "onStart:  called")
    }

    //For onResume()

    override fun onResume() {
        super.onResume()
        Log.d("Activity", "onResume:  called")
    }

    //For onpause()

    override fun onPause() {
        super.onPause()
        Log.d("Activity", "onPause:  called")
    }

    //For onStop()

    override fun onStop() {
        super.onStop()
        Log.d("Activity", "onStop:  called")
    }

    //For onRestart()
    override fun onRestart() {
        super.onRestart()
        Log.d("Activity" ,"onRestart:  called")
    }

    //For onDestroy() ->this is very impotent method all Apps
    override fun onDestroy() {
        super.onDestroy()
        Log.d("Activity", "onDestroy:  called")
    }




}

@Composable
fun MyScreen(viewModel:MyViewModel = viewModel()){

    val counter by viewModel.counter.collectAsState()
    val localLifecycleowner = LocalLifecycleOwner.current

    // LifeCycle Observer(DisposableEffect ek Composable ka Side Effect hota hai )
    // DispoableEffect run time pe kaam karta hai
    DisposableEffect(localLifecycleowner) {
        val observer = LifecycleEventObserver {_,event ->
            when(event){
                Lifecycle.Event.ON_START -> Log.d("Activity", "MyScreen: ON_START")
                Lifecycle.Event.ON_RESUME -> Log.d("Activity","myScreen: ON_RESUME")
                Lifecycle.Event.ON_PAUSE -> Log.d("Activity","MyScreen: ON_PAUSE")
                Lifecycle.Event.ON_STOP -> Log.d("Activity","MyScreen: ON_STOP")
                Lifecycle.Event.ON_DESTROY -> Log.d("Activity","MyScreen: ON_DESTROY")
                Lifecycle.Event.ON_CREATE -> Log.d("Activity","MyScreen : ON_CREATE")
                Lifecycle.Event.ON_ANY -> Log.d("Activity","MyScreen: ON_ANY")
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
        verticalArrangement = Arrangement.Center) {
        Text("Counter : $counter", fontSize = 50.sp)


    }



}
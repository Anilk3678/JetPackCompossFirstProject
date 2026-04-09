package com.example.jetpackcompossfirstproject.StateManagmentComponenet.ViewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class CounterViewModel : ViewModel() {

    var count by mutableStateOf('A')

    fun Increment (){
        if (count < 'Z') {
            count++
        }
    }
    fun Decrement (){
        if (count > 'A') {
            count--
        }
    }
}
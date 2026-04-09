package com.example.jetpackcompossfirstproject.ActivityLifeCycle

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class MyViewModel: ViewModel() {

    private val _counter= MutableStateFlow(0)

    val counter : StateFlow<Int> = _counter

    fun Increment (){
        _counter.value =_counter.value+1
    }
}
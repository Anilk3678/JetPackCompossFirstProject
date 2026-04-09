package com.example.jetpackcompossfirstproject.AppComponents.IntentsChapter

import android.content.Intent
import android.widget.Button
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreenForIntent(modifier: Modifier = Modifier) {

//    Text("Home Screen", fontSize = 100.sp,
//        modifier = Modifier.padding(100.dp))

    val context = LocalContext.current

    Column(modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Button(onClick={
            val intnet = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_EMAIL,arrayOf("anild3678@gmail.com"))
                putExtra(Intent.EXTRA_SUBJECT,"Hello Anil")
                putExtra(Intent.EXTRA_TEXT,"this is a Email for hgggk")
            }
            context.startActivity(intnet)
        }) {
            Text("Open Mail")

        }

    }

}
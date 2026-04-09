package com.example.jetpackcompossfirstproject.AlertDialog

import android.R.attr.contentDescription
import android.app.AlertDialog
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.DialogProperties

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MyAlertDialog () {

    var openDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center

    ) {
        Card(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("My Item", fontSize = 26.sp)

                IconButton(onClick = {openDialog=true}) {
                    Icon(imageVector = Icons.Default.Delete,
                    contentDescription = "Delete Icon"
                    )

                }
            }

        }
    }
    if (openDialog){
        AlertDialog(
            onDismissRequest = { openDialog= false },
            title ={Text(text = "Delete Item")},
            text = {Text(text = "Are you sure you want to delete this item?")},
            confirmButton = { TextButton(onClick = {}){Text("Delete")} },
            dismissButton = {TextButton(onClick = {openDialog =false}) {Text("Cancel") }},
            shape = RoundedCornerShape(12.dp),
            containerColor = Color.Yellow,
           tonalElevation = 5.dp


        )

    }


}
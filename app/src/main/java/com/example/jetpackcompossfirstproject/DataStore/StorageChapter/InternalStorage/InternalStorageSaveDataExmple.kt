package com.example.jetpackcompossfirstproject.DataStore.StorageChapter.InternalStorage

import android.content.Context
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import java.io.File


@Composable
fun InternalStorageExample(context: Context){

 var inputText by remember { mutableStateOf("") }
 var loadteddata by remember { mutableStateOf("") }

 Column(modifier = Modifier.fillMaxSize(),
  horizontalAlignment = Alignment.CenterHorizontally,
  verticalArrangement = Arrangement.Center) {


  OutlinedTextField(
   value = inputText,
   onValueChange = { inputText = it },
   label = { Text("Enter Text to save ") },
   maxLines = 3
  )

  Button(onClick = {
  context.openFileOutput("InternalExampleFile.txt", Context.MODE_PRIVATE).use {
   it.write(inputText.toByteArray())

  }

  }) {
   Text("Save Data to Internal Storage")

  }
// internal storage Change location of file (Create a Custom Folder)
  Button(onClick = {
   val notesDictory1= File(context.filesDir, "NotesFolder2")
   if (!notesDictory1.exists()) notesDictory1.mkdirs()
   val file= File(notesDictory1,"NotesFolder2.txt")

   file.writeText(inputText)
  }) {
   Text("Change location  Data to Internal Storage")
  }

  // External Storage (Default folder specif (Address) by given Android )
  Button(onClick = {
   val file = File(context.getExternalFilesDir(null),"ExternalStorageFolder.txt")
   file.writeText(inputText)
  }) {
   Text("Save data in External Storage ")
  }

 Button(onClick = {
  // Read Data

  loadteddata= context.openFileInput("InternalExampleFile.txt").bufferedReader().use {
   it.readText()
  }

 }) {

  Text("Show Data from Internal Storage")
 }
  Text("Show Data : $loadteddata")


 }
}



@Preview(showBackground = true, showSystemUi = true)
@Composable
 fun PreviewUi () {
 val context = LocalContext.current // Ui ko show karne ke liye LocalContext ko define kiya hai
  InternalStorageExample(context)



}
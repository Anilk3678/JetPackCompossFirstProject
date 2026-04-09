package com.example.jetpackcompossfirstproject.DataStore.StorageChapter.ExternalStorage

//noinspection UsingMaterialAndMaterial3Libraries
import android.content.Context
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Button
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import java.io.File


@Composable
 fun ExternalStorageExample(context: Context) {

  var inputtext by remember { mutableStateOf("") }
 var showdata by remember { mutableStateOf("") }

 Column(modifier = Modifier.fillMaxSize(),
  horizontalAlignment = Alignment.CenterHorizontally,
  verticalArrangement = Arrangement.Center
 ){
  OutlinedTextField(value = inputtext,
   onValueChange = {inputtext=it},
   label = {Text(text = "Enter Text for data save external files")},
   maxLines = 3,
   modifier = Modifier
    .fillMaxWidth()
    .padding(horizontal = 10.dp)
  )
  Spacer(Modifier.height(20.dp))
  Button(onClick = {
   val file = File(context.getExternalFilesDir(null),"ExternalStorageFile.txt")
   file.writeText(inputtext)
  }
  ) {

   Text("Save Data to External Storage")
  }

  Button(onClick = {
   showdata= context.openFileInput("ExternalStorageFile.txt").bufferedReader().use {
    it.readText()
   }
  }) {
   Text("SHow Data from External Storage")
  }
  Text("Show Data $showdata")



 }


}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun showfileui() {

 val context = LocalContext.current
 ExternalStorageExample(context)
 
}
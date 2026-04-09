package com.example.jetpackcompossfirstproject.DataStore.StorageChapter.ExternalStorage

import android.content.ContentValues
import android.content.Context
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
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
fun CustomLocationFolderOfExternalStoarge (context : Context) {
    
    var EditText by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        OutlinedTextField(value = EditText,
            onValueChange = {EditText = it},
            label = {Text("Enter Your Text")},
            maxLines = 2,
            singleLine = true
        )
        Spacer(Modifier.height(20.dp))

        Button(onClick = {
            val DocumentDirectory = context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS)
            // Ab Condition lagaye ge ki agar document naam ki file phele se exites hai to whi rahe gi nhi to new Documents ke naam se folder create kare ge
            if (!DocumentDirectory!!.exists()) DocumentDirectory.mkdirs()
            val file = File(DocumentDirectory,"Documents.txt")
            file.writeText(EditText)

        }) {
            Text("Save Data to Android Folder in Custom Location Folder")
        }

        // Public ko show karne ke liye custom folder
        Button(onClick = {
            // First hum Condition lagye ge ki Android api 29 se ya Android10+ ho ya nhi

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) { // Jo Q hai wo Android ka version name hai
            val values = ContentValues().apply {
                put(MediaStore.Downloads.DISPLAY_NAME, "PublicFolder.txt")
                put(MediaStore.Downloads.MIME_TYPE, "text/plain")
                put(MediaStore.Downloads.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS)

            }
                val resolver = context.contentResolver
                val uri = resolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI,values)
                uri?.let {
                    resolver.openOutputStream(it)?.use { os ->
                        os.write(EditText.toByteArray())
                        os.close()

                    }
                }

            } else {
                Toast.makeText(context,"Public Documents Folder requied for Android 10 and above ",
                    Toast.LENGTH_SHORT).show()
            }

        }) {
            Text("Public Folder")
        }

    }





}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun showCustomLocation() {
    val context = LocalContext.current
    CustomLocationFolderOfExternalStoarge(context)


}
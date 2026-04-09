package com.example.jetpackcompossfirstproject.AppComponents.IntentsChapter.Implicit_Intent

import android.Manifest
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MyImplicitIntentExample() {

    val context = LocalContext.current

    // Implicit Intent me hum System ko batate hai ki humko ek action perform karan hai or system khud decide karta hai ki kya perform karna hai
    Column(modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        //For Open Website
        Button(onClick = {
            val intent = Intent(Intent.ACTION_VIEW)
            intent.data = Uri.parse("https://www.youtube.com/")
            context.startActivity(intent)
        }
        ) {
            Text("Open Website")
        }

        Spacer(Modifier.padding(top = 20.dp))

        //For Open DialPad
        Button(onClick = {
            val intent = Intent(Intent.ACTION_DIAL)
            intent.data = Uri.parse("tel:9876543210")
            context.startActivity(intent)
        }){
            Text("Open Dialer")
        }
        Spacer(Modifier.padding(top = 20.dp))

        //For Open mails App
        Button(onClick = {
            val intent = Intent(Intent.ACTION_SEND).apply {
                type ="text/plain" // MIME TYPE // Multipurpose Internet Mail Extensions(like:- "text/plain", image/*, Video/*)
                putExtra(Intent.EXTRA_EMAIL,arrayOf("test@gmail.com"))
                putExtra(Intent.EXTRA_SUBJECT,"Hello Anil")
                putExtra(Intent.EXTRA_TEXT,"this is a email")
            }
            context.startActivity(intent)

        }){
            Text("Open Mail")

        }

        CameraPermissionExample()
    }





}

@Composable
// For Camera Permission Access From User
fun CameraPermissionExample() {
    val context = LocalContext.current
    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicturePreview()
    ) { bitmap ->
        // Yahan tumhe captured photo ka Bitmap milta hai
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            cameraLauncher.launch(null)
        } else {
            Toast.makeText(context, "Camera permission denied", Toast.LENGTH_SHORT).show()
        }
    }

    Button(onClick = {
        permissionLauncher.launch(Manifest.permission.CAMERA)
    }) {
        Text("Open CameraNext")
    }
}

package com.example.jetpackcompossfirstproject.DataStore.StorageChapter.ExternalStorage

import android.content.ContentValues
import android.content.Context
import android.graphics.Bitmap
import android.provider.MediaStore
import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.platform.LocalContext

fun SaveImageToDocuments(context: Context, bitmap: Bitmap){
    val values = ContentValues().apply {

        //ContentValues Banana(Image Folder Target)

        //File ka Naam
        put(MediaStore.MediaColumns.DISPLAY_NAME, "Image.jpg")
        put(MediaStore.MediaColumns.MIME_TYPE, "image/jpeg")
        put(MediaStore.MediaColumns.RELATIVE_PATH, "Images/Documents")

    }
    val uri = context.contentResolver.insert(
        MediaStore.Files.getContentUri("external"), values
    )
    uri?.let {
        context.contentResolver.openOutputStream(it)?.use { output->
            bitmap.compress(Bitmap.CompressFormat.JPEG,100,output)
        }
    }
}

@Composable
fun SavePhotoToDocumentsButton(bitmap: Bitmap){
    val context = LocalContext.current
    Button(onClick = {
        SaveImageToDocuments(context,bitmap)
    }) {
        Text("Save photo to Documents")
    }

}
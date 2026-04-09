package com.example.jetpackcompossfirstproject.DataStore.StorageChapter

import android.content.Context
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Button
import androidx.compose.material.MaterialTheme
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun SharedPreferencesStorageUi(context : Context) {

    var inputText by remember { mutableStateOf("") }
    var loadteddata by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("📂 Android Storage Demo ", style = MaterialTheme.typography.subtitle1)
        OutlinedTextField(
            value = inputText,
            onValueChange = { inputText = it },
            label = { Text("Enter Text to save ") },
            maxLines = 3
        )
        Spacer(Modifier.height(20.dp))

        Button(onClick = {
            // Data ko save SharedPreference me Save karne ke liye Sasbe phele hume ek variable bana hai jo file ke liye hoga
            val sharedPref = context.getSharedPreferences("MyFloder", Context.MODE_PRIVATE)

            // ab jo bi value hume isme dalna hai useke liye hume ese edit karwana hoga (like - .edit()  )
            sharedPref.edit() // Edit humane esko isliye kiya hai kyo ki hum esme edit kar ke value put kar sakte hai
                .putString("user_name",inputText) // hum jo data save kare ge uska ya pe Key-value (or) Type be dena hoga (.putString) me
                .putString("password", "123456")
                .putString("Adress", "Sari piapl thal ")
                .apply()  // Ese all Data and runtime user data ko save kare ga to wo be save ho jaye ga
        }) {
            Text("Save Data to SharedPrefernec ")

        }

        Spacer(Modifier.height(20.dp))

        // Ab Hum Data ko Access ya show ya Dekne ke liye of SharedPrefernece se
        // Access ya show hum tab he kar sakte hai jab tak hum upar ki tarah banye ge nhi to data access nhi hoga

        Button(onClick = {
            val sharedPref = context.getSharedPreferences("MyFloder", Context.MODE_PRIVATE)

            //ab hume data ko get karne ke liye varible banaye ge jise hume data mil sake
            val username = sharedPref.getString("user_name", "")
            val password = sharedPref.getString("password", "")
            val address = sharedPref.getString("Adress", "")

            // Hum Data ko ek Variable me rake ge uske baad show kare ge ya direct be de sakte ho
             loadteddata="user_name: $username" + " password : $password" + "Adress : $address"




        }) {
            Text("📂 Show Data of SharedPrefernece")

        }
        Spacer(Modifier.height(20.dp))

        // For Data Clear of Shared Preferences
        Button(onClick = {
            val sharedPref = context.getSharedPreferences("MyFloder", Context.MODE_PRIVATE)
            sharedPref.edit().clear().apply()
        }) {
            Text("😵‍💫 Clear Data of SharedPrefernece")
        }


        if (loadteddata.isNotEmpty()){
            Text(text = loadteddata, fontSize = 20.sp)
        }




    }



}




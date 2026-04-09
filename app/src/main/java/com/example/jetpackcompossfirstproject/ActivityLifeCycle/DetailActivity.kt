package com.example.jetpackcompossfirstproject.ActivityLifeCycle

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.jetpackcompossfirstproject.R

class DetailActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val userDataRecieved = intent.getParcelableExtra<User>("user_data")

        setContent {
            UserDataShow(userDataRecieved)
        }
    }
@Composable
  fun UserDataShow(user: User?) {

    Column (
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Text("Name : ${user?.name}")
        Text("Email : ${user?.email}")
        Text("Phone : ${user?.phone}")
        Text("Address : ${user?.address}")
      Text("Employed :${if (user?.employed==true)"Yes" else "No"} ")
    }
  }
}
package com.example.jetpackcompossfirstproject.Practise.PractiseActivity

import android.os.Bundle
import android.service.autofill.UserData
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.jetpackcompossfirstproject.R

class ReciverActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val userDataRecived =intent.getParcelableExtra<UserDetails>("user_agent")

        setContent {
            UserDataReciver(userDataRecived)

        }
    }
}

@Composable
fun UserDataReciver (userData: UserDetails?){

    Column (
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Text("Name : ${userData?.name}",fontSize = 26.sp)
        Spacer(Modifier.height(16.dp))
        Text("Email : ${userData?.email}",fontSize = 26.sp)
        Spacer(Modifier.height(16.dp))
        Text("Phone : ${userData?.phone}",fontSize = 26.sp)
        Spacer(Modifier.height(16.dp))
        Text("Address : ${userData?.address}", fontSize = 26.sp)
        Spacer(Modifier.height(16.dp))

        Box(
            modifier = Modifier
                .size(200.dp)
                .clip(CircleShape)
                .background(Color.LightGray),
            contentAlignment = Alignment.Center

        ){
            Image(
                painter = painterResource(userData?.image?: R.drawable.myphoto),
                contentDescription = null,
                modifier = Modifier.size(180.dp)

            )


        }



    }

}
package com.example.jetpackcompossfirstproject.AppComponents.IntentsChapter.Explicit_Intent

import android.app.Service
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.IBinder
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetpackcompossfirstproject.SecondActivity

@Preview(showSystemUi = true, showBackground = true)
@Composable
fun ExplicitIntentExample() {

    val context = LocalContext.current

    //Explicit Intent ke Andar hum kya kya kar sakte hai ( like:- StartActivity , services ,BroadcastReciver)
    Column(modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Login", fontSize = 36.sp, modifier = Modifier.padding(top = 100.dp))
        Spacer(Modifier.height(40.dp))

        Column(modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.Start) {
            Text("Username", fontSize = 16.sp)
            Spacer(Modifier.height(1.dp))

            OutlinedTextField(
                value = "",
                onValueChange = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
                label = {Text("Enter Username")},
                shape = RoundedCornerShape(16.dp)
            )
            Spacer(Modifier.height(1.dp))

            OutlinedTextField(
                value = "",
                onValueChange = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
                label = {Text("Enter Username")},
                shape = RoundedCornerShape(16.dp)
            )
            Spacer(Modifier.height(10.dp))

            Button(onClick = {
                val intent = Intent(context, SecondActivity::class.java)
                context.startActivity(intent)
            },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(30.dp)
            ){
                Text("Login")

            }
            StartMyServices()
            StartMyBroadcast()




        }


    }


}

@Composable
fun StartMyBroadcast() {
    val context = LocalContext.current
    Button(onClick = {
        val intent = Intent(context, MyReceiver::class.java)
        context.sendBroadcast(intent)
    },
        modifier = Modifier.fillMaxWidth().padding(16.dp)
    ){
        Text("Start My Broadcast✅")
    }
}

@Composable
fun StartMyServices() {

    val context = LocalContext.current
// Services ke liye hume ek class create karni hoti hai Aalag se niche exmple me deko
    Button(onClick = {
        val intent = Intent(context, MyServices::class.java)
        context.startService(intent)
    },
        modifier = Modifier.fillMaxWidth().padding(16.dp)
    ) {
        Text("Start My Services✅")
    }
    
}

// Example class of Services or Service se extent karna hai or eske member ko override karna hai
class MyServices : Service() {
    // Hume ek function ko override karna hotra hai or ese ye hota hai ki jo be hum-
    // -Action perform karna hota hai wo eske Andar hota hai

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {

        Toast.makeText(this,"Service Started✅",Toast.LENGTH_SHORT).show()
        return START_NOT_STICKY
//        return super.onStartCommand(intent, flags, startId)
        // ese start karne pe abi Unable to start service Intent aye ga kyo ki ese Abi Service mili nhi rahi hai to eske liye hume AndroidManifest me Application ke block me Register karna ho ta hai ( <service android:name=".AppComponents.MyServices"/> )
    }
    override fun onBind(intent: Intent?): IBinder? = null




}

//Example class of Broadcast
class MyReceiver : BroadcastReceiver() {
    // Hume ek function ko override karna hotra hai or ese ye hota hai ki jo be hum-
    // -Action perform karna hota hai wo eske Andar hota hai
    override fun onReceive(context: Context?, intent: Intent?) {
        Toast.makeText(context,"Broadcast Receiver Started✅",Toast.LENGTH_SHORT).show()
    }


}
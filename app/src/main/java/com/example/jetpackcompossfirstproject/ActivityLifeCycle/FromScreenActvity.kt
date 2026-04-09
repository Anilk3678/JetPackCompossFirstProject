package com.example.jetpackcompossfirstproject.ActivityLifeCycle

import android.content.Intent
import android.os.Bundle
import android.os.Parcelable
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.Button
import androidx.compose.material.Checkbox
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.jetpackcompossfirstproject.R
import com.example.jetpackcompossfirstproject.ui.theme.JetPackCompossFirstProjectTheme
import kotlinx.parcelize.Parcelize

class FromScreenActvity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            JetPackCompossFirstProjectTheme {
                FormScreen { userData ->
                      // Ye ek data bejane ke liye hum Intent method ka use kar rahe hai na ki Navigation ka

                        val intent = Intent(this, DetailActivity::class.java)
                        intent.putExtra("user_data", userData)
                        startActivity(intent)



                }
            }
        }
    }
}
@Parcelize
data class User(
    val name: String,
    val email: String,
    val phone: String,
    val address: String,
    val employed: Boolean
): Parcelable


@Composable
fun FormScreen(onSubmit: (User) -> Unit) {

    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var employed by remember { mutableStateOf(false) }

    Column (modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Name") })
        OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") })
        OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("Phone") })
        OutlinedTextField(value = address, onValueChange = { address = it }, label = { Text("Address") })

        Row {
            Checkbox(checked = employed, onCheckedChange = {employed=it})
        }
        Button(onClick = {
            val user = User(
                name,email,phone,address,employed  // ese hum bundle me data ko pass/beje ge dusari screen me
            )
            onSubmit(user)  // Pass the user object to the onSubmit callback
        }) {
            Text("Submit")
        }
    }



}
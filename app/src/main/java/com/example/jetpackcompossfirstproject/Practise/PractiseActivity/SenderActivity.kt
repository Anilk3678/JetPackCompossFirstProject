package com.example.jetpackcompossfirstproject.Practise.PractiseActivity

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.jetpackcompossfirstproject.R
import com.example.jetpackcompossfirstproject.ui.theme.JetPackCompossFirstProjectTheme

class SenderActivity : ComponentActivity()  {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            JetPackCompossFirstProjectTheme {
//                GetDataScreen{ UserAgent ->
//                    val intent = Intent(this, ReciverActivity::class.java)
//                    intent.putExtra("user_agent", UserAgent)
//                    startActivity(intent)
//
//                }




            }
        }
    }
}
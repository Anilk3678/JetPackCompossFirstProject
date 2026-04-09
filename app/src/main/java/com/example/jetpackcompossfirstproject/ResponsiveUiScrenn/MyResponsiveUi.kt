package com.example.jetpackcompossfirstproject.ResponsiveUiScrenn

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@SuppressLint("UnusedBoxWithConstraintsScope")
@Preview(showBackground = true, showSystemUi = true)
@Composable
 fun MyResponsiveUiScreen () {

    BoxWithConstraints {
        if (maxWidth < 600.dp) {
            Text("Phone layout")
        } else {
            Text("Tablet layout")
        }
    }

}
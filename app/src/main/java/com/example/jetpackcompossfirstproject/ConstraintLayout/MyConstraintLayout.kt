package com.example.jetpackcompossfirstproject.ConstraintLayout

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import com.example.jetpackcompossfirstproject.R

@Preview(showSystemUi = true, showBackground = true)
@Composable
 fun MyConstraintLayout() {

        ConstraintLayout(
            modifier = Modifier.fillMaxSize()
        ) {
                    // For Define References
            val (box1, box2, text) = createRefs()

            // For GuidLine
            val startGuideLine = createGuidelineFromStart(0.08f)
            val endGuideLine = createGuidelineFromStart(0.02f)
            val topGuideLine = createGuidelineFromStart(0.2f)
            val bottomGuideLine = createGuidelineFromStart(0.2f)



        val barrier = createBottomBarrier(box1, box2)

        Box(
            modifier = Modifier.size(300.dp)
                .background(Color.Magenta)
                .constrainAs(ref = box1){
                    top.linkTo(parent.top, margin = 200.dp)
                    start.linkTo(topGuideLine)
                }

        )
        Box(Modifier.size(200.dp)
            .background(Color.DarkGray)
            .constrainAs(ref = box2){
                top.linkTo(box1.bottom, margin = 5.dp)
                start.linkTo(box1.start)
            }


        )
        Text("Anil kumar",
            color = Color.Blue,
            fontSize = 26.sp,
            modifier = Modifier.constrainAs(ref = text){
                top.linkTo(box2.bottom)
                start.linkTo(startGuideLine)
            }

        )
        }
    }


package com.example.jetpackcompossfirstproject.CoreComponent

import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


// How to give style in text?
@Composable
fun SimpleTextStyle(){
    Box(modifier = Modifier.padding(top = 60.dp, start = 12.dp, end = 10.dp), contentAlignment = Alignment.Center){

        Text(
            "Hello JetPack Compose",
             color= Color.Black,
            fontSize= 30.sp,
            fontStyle = FontStyle.Italic,
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.SemiBold,
            style = TextStyle(
                shadow= Shadow(color = Color.Red, blurRadius = 10f)
            )

            )

    }
}


// How to apply brush and How to apply diffrent difrent color in Text?
@Composable
fun ColorFullText(){
    val rainbowColors = listOf(
        Color.Red,
        Color.Blue,
        Color.Yellow,
        Color.Cyan,
        Color.Green,
        Color.Magenta
    )

    Box(modifier=Modifier.padding(top = 120.dp, start = 12.dp, end = 12.dp), contentAlignment = Alignment.Center){
        Text(
            text= buildAnnotatedString {

                append("Do not allow people to dim your shine \n")

                withStyle(
                    SpanStyle(
                        brush = Brush.linearGradient(colors = rainbowColors)

                    )
                ){
                    append("beacause they are blinded.")
                }
                append("\ntell them what you can do")
            }
        )


    }

}

@Composable
fun TextMarquee() {    // Text Ko Horizental Scroll karna (Called -> Marquee )
    Box(modifier= Modifier.fillMaxSize(), contentAlignment = Alignment.Center)
    {
        Text("hey this is Anil kumar,Anil kumar is a Graduate person And he is 28 years old and he lives in delhi but permanent lives in Azamgarh",
            modifier = Modifier.basicMarquee(), // This is a Scrolled of text in horizental. this is a method
            fontSize = 50.sp, color = Color.Red,
            fontStyle =FontStyle.Italic, fontWeight = FontWeight.Bold,
            fontFamily= FontFamily.Serif, style = TextStyle(shadow = Shadow(color = Color.Red, blurRadius = 10f)),
         //   overflow = TextOverflow.Ellipsis  //-> this a overFlow method Like-> (...) jo sentance ke last me three (...) show hota hai jise hume pata chalta hai ki abi or line bachi hai ue uske liye use karte hai
        )
    }
}

@Preview(showSystemUi = true)
@Composable
fun SimpleTextPreview(){
    SimpleTextStyle()  //function called
    ColorFullText() //function called
    TextMarquee()
}




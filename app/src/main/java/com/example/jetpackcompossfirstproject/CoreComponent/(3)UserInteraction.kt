package com.example.jetpackcompossfirstproject.CoreComponent

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.text.selection.DisableSelection
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withLink
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp

//@Preview(showSystemUi = true)
@Composable
fun SelectableText() {

    val context= LocalContext.current  // for Toast variable
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
        SelectionContainer {
            Column {

                Text("This is Selectable Text", fontSize = 30.sp, color = Color.Red)
                Text("This is Selectable Text2",fontSize = 28.sp, color = Color.Blue)
                Text("This is Selectable Text3",fontSize = 26.sp, color = Color.Cyan)
                Text("This is Selectable Text4",fontSize = 24.sp, color = Color.Magenta)

                DisableSelection {
                    Text("This is not Setectable Text",fontSize = 30.sp, color = Color.Red)
                    Text("This is not Setectable Text2",fontSize = 28.sp, color = Color.Gray)
                    Text("This is not Setectable Text3",fontSize = 26.sp, color = Color.Green)
                    Text("This is not Setectable Text4",fontSize = 24.sp, color = Color.Black)
                    Text("This is not Setectable Text5",fontSize = 24.sp, color = Color.Gray)

                }
                
               Text("Click text", modifier = Modifier.clickable(onClick = { Toast.makeText(context,"Clickable",
                   Toast.LENGTH_SHORT).show()}))
            }

        }
        
    }


}
@Preview(showSystemUi = true)
@Composable
fun LinkAdd(){
    val UriHandler = LocalUriHandler.current

    Box(modifier=Modifier.fillMaxSize().background(color =Color.White),
        contentAlignment = Alignment.Center)
    {

        Text(

            buildAnnotatedString{

                append("Please click this Link?  ",)



                val link= LinkAnnotation.Url(
                    "https://www.youtube.com/",

                TextLinkStyles(
                        SpanStyle(
                            fontSize = 20.sp,
                            color = Color.Blue)
                    )

                ){
                    val url =(it as LinkAnnotation.Url).url
                    UriHandler.openUri(url)
                }
                withLink(link){
                    append("YouTube")
                }

            }
        )

    }
}
//@Preview(showSystemUi = true)
//@Composable
//private fun showUI() {
//
//    SelectableText()
//
//}





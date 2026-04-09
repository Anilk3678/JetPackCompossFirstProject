package com.example.jetpackcompossfirstproject.Fundamental_Chapter

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.jetpackcompossfirstproject.R


@Composable
fun AccessStringResource(){

    Box(
        modifier= Modifier.fillMaxSize(),contentAlignment= Alignment.TopStart
    ){
        Text(text = stringResource(R.string.my), color = colorResource(R.color.black))
    }
}

@Composable
fun ImageAccess(){

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center){

    }
    Image(painter= painterResource(R.drawable.morningsun), contentDescription = null)




}

@Preview(showSystemUi = true)
@Composable
fun AccessResourcePreview(){
   AccessStringResource()
    ImageAccess()
}

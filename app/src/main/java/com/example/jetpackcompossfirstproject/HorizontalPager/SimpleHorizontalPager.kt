package com.example.jetpackcompossfirstproject.HorizontalPager

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Text
import androidx.compose.material3.Button
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.jetpackcompossfirstproject.R
import com.google.accompanist.pager.HorizontalPager
import com.google.accompanist.pager.rememberPagerState
import kotlinx.coroutines.launch

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun SimpleHorizontalPager() {

    //Very important parameter for page indicator
    val pageState = rememberPagerState()
    val pageCount = 5

    val scope = rememberCoroutineScope()


    val scrollImage=listOf(
        images(R.drawable.myphoto),
        images(R.drawable.musicback),
        images(R.drawable.realimagebackground),
        images(R.drawable.download),
        images(R.drawable.musicbackground),
    )

   Column(modifier = Modifier
        .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
       verticalArrangement = Arrangement.Center
    ){
        HorizontalPager(pageCount, state = pageState,
            modifier = Modifier.fillMaxWidth().height(200.dp)) {

                Box(modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center) {

//                    Image(painter = painterResource(R.drawable.myphoto),
//                        contentDescription = "Image",
//                        modifier = Modifier.fillMaxSize(),
//                        contentScale = ContentScale.Fit
//                    )
//                    Spacer(Modifier.height(10.dp))

                  Image(painter = painterResource(scrollImage[it].image),
                      contentDescription = "Image",
                      )
                }


        }





    }
    Column (modifier = Modifier.fillMaxSize().padding(bottom = 50.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Bottom
    ){
        Button(onClick = {
            scope.launch {
                pageState.animateScrollToPage(pageState.currentPage+1) // Esko access karne ke liye phele hume courotin use karna hoga kyo ki ye susbend function hai
            }

        }) {
            Text("Next")
        }
        Row {
            repeat(pageCount){
                pageIndicator(selected = pageState.currentPage == it)
            }

        }
    }


}

@Composable
fun pageIndicator (selected : Boolean){

    Box(modifier = Modifier.size(10.dp)
        .background(color = if (selected) Color.Red else Color.Gray,
            shape = RoundedCornerShape(5.dp)
            )


    )




}

//For Data Class
data class images(
    val image : Int
)
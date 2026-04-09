package com.example.jetpackcompossfirstproject.OnBoardingComponent

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OnBoardingPageScreen(onFinish: () -> Unit = {}) {
    val pagerState = rememberPagerState{
        OnboardingPageItem.entries.size
    }
    val scope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(
                        onClick = onFinish
                    ) {
                        Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Back Arrow")
                    }

                },
                title = {
                    Text("OnBoarding Screen")
                }
            )
        },
        containerColor = Color.White,
        bottomBar = {
            Button(onClick = {
                scope.launch {
                    if (pagerState.currentPage<OnboardingPageItem.entries.lastIndex){
                        pagerState.scrollToPage(pagerState.currentPage+1)
                    }else{
                        onFinish.invoke()

                    }
                }
            },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Blue
                ),
                modifier = Modifier.fillMaxWidth()
                    .height(100.dp)

                    .windowInsetsPadding(WindowInsets.navigationBars)) {
                Text(if (pagerState.currentPage<OnboardingPageItem.entries.lastIndex) "Next" else "Continue")
            }
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier.fillMaxSize().padding(innerPadding)
        ) {
            // Yaha pe Horizontal Pager Create kare ge
            HorizontalPager(
                state = pagerState,
                modifier = Modifier.weight(1f),

            ) { page ->
                val item = OnboardingPageItem.entries[page]
                Column(
                    modifier = Modifier.fillMaxSize().padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center

                ) {
                    Image(
                        painter = painterResource(item.image),
                        contentDescription = null,
                        modifier = Modifier.size(500.dp)
                    )
                    Spacer(modifier = Modifier.height(20.dp))

                    Text(
                        text = item.title,
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Green
                    )
                    Spacer(modifier = Modifier.height(20.dp))

                    Text(
                        text = item.description,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Red,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Row(
                        modifier = Modifier.align(Alignment.CenterHorizontally),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        // Ab hum ek Function create kare ge repeat ke naam se
                        repeat(OnboardingPageItem.entries.size){ index ->
                            val color = if (pagerState.currentPage == index) Color.Blue else Color.LightGray
                            Box(
                                modifier = Modifier.padding(4.dp).size(if (pagerState.currentPage== index)12.dp else 8.dp)
                                    .background(color, shape = MaterialTheme.shapes.small)
                            )
                        }
                    }

                }


            }

        }

    }

}
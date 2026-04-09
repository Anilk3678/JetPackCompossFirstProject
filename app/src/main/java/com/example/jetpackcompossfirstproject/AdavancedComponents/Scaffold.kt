package com.example.jetpackcompossfirstproject.AdavancedComponents

import android.graphics.fonts.FontFamily
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetpackcompossfirstproject.R
import com.example.jetpackcompossfirstproject.ui.theme.DarkRed
import com.example.jetpackcompossfirstproject.ui.theme.MyOrange

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showSystemUi = true, showBackground = true)
@Composable
fun ScaffoldExample(){

    val context= LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(


                title ={ Text("Neat Roots", color = Color.White,
                    fontFamily = androidx.compose.ui.text.font.FontFamily.Serif,
                    fontWeight = FontWeight.Bold,

                ) },
                navigationIcon = {
                    Icon(
                        imageVector = Icons.Default.Menu,
                        contentDescription = "Menu Icon",
                        modifier = Modifier.padding(horizontal = 8.dp).size(28.dp)
                    )
                },
                actions = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search Icon",
                        modifier = Modifier.padding(horizontal = 8.dp).size(28.dp)
                            .clickable(onClick = { Toast.makeText(context,"Search Clicked",Toast.LENGTH_SHORT).show()})
                    )
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "Person Icon",
                        modifier = Modifier.padding(horizontal = 8.dp).size(28.dp)
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MyOrange,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White,
                    actionIconContentColor = Color.White
                ),

            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = MyOrange,
                contentColor = Color.White
            ) {
                NavigationBarItem(
                    selected = true,
                    onClick = {},
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Home,
                            contentDescription = "Home Icon",
                            tint = Color.DarkGray
                        )
                    },
                    label = {Text(text = "Home",)},
                    colors =NavigationBarItemDefaults.colors(
                        selectedIconColor = Color.White,
                        selectedTextColor = Color.White,
                        indicatorColor = Color.White,
                        unselectedIconColor = Color.DarkGray,
                        unselectedTextColor = Color.DarkGray,
                        disabledIconColor = Color.DarkGray,
                        disabledTextColor = Color.DarkGray,

                    )

                )
                NavigationBarItem(
                    selected = true,
                    onClick = {},
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Search Icon",
                            tint = Color.DarkGray
                        )
                    },
                    label = {Text(text = "Search",)},
                    colors =NavigationBarItemDefaults.colors(
                        selectedIconColor = Color.White,
                        selectedTextColor = Color.White,
                        indicatorColor = Color.White,
                        unselectedIconColor = Color.DarkGray,
                        unselectedTextColor = Color.DarkGray,
                        disabledIconColor = Color.DarkGray,
                        disabledTextColor = Color.DarkGray,

                        )

                )
                NavigationBarItem(
                    selected = true,
                    onClick = {},
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "Person Icon",
                            tint = Color.DarkGray
                        )
                    },
                    label = {Text(text = "Profile",)},
                    colors =NavigationBarItemDefaults.colors(
                        selectedIconColor = Color.White,
                        selectedTextColor = Color.White,
                        indicatorColor = Color.White,
                        unselectedIconColor = Color.DarkGray,
                        unselectedTextColor = Color.DarkGray,
                        disabledIconColor = Color.DarkGray,
                        disabledTextColor = Color.DarkGray,

                        )

                )

            }
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {},
                containerColor = MyOrange,
                contentColor = Color.White

            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add Icon"
                )
            }
        },


    ) { innerPadding ->

        Column(
            modifier = Modifier.fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.Gray,
                    contentColor = Color.White
                )
            ) {
                Row(

                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.myphoto),
                        contentDescription = "My photo",
                        modifier = Modifier.clip(shape = CircleShape)

                    )
                    Text("My Name is Anil kumar ", fontSize = 30.sp,
                        modifier = Modifier.padding(horizontal = 8.dp,).padding(top = 5.dp))
                }
            }
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.Gray,
                    contentColor = Color.White
                )
            ) {
                Row(

                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.myphoto),
                        contentDescription = "My photo",
                        modifier = Modifier.clip(shape = CircleShape)

                    )
                    Text("My Name is Anil kumar ", fontSize = 30.sp,
                        modifier = Modifier.padding(horizontal = 8.dp,).padding(top = 5.dp))
                }
            }
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.Gray,
                    contentColor = Color.White
                )
            ) {
                Row(

                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.myphoto),
                        contentDescription = "My photo",
                        modifier = Modifier.clip(shape = CircleShape)

                    )
                    Text("My Name is Anil kumar ", fontSize = 30.sp,
                        modifier = Modifier.padding(horizontal = 8.dp,).padding(top = 5.dp))
                }
            }
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.Gray,
                    contentColor = Color.White
                )
            ) {
                Row(

                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.myphoto),
                        contentDescription = "My photo",
                        modifier = Modifier.clip(shape = CircleShape)

                    )
                    Text("My Name is Anil kumar ", fontSize = 30.sp,
                        modifier = Modifier.padding(horizontal = 8.dp,).padding(top = 5.dp))
                }
            }
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.Gray,
                    contentColor = Color.White
                )
            ) {
                Row(

                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.myphoto),
                        contentDescription = "My photo",
                        modifier = Modifier.clip(shape = CircleShape)

                    )
                    Text("My Name is Anil kumar ", fontSize = 30.sp,
                        modifier = Modifier.padding(horizontal = 8.dp,).padding(top = 5.dp))
                }
            }
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.Gray,
                    contentColor = Color.White
                )
            ) {
                Row(

                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.myphoto),
                        contentDescription = "My photo",
                        modifier = Modifier.clip(shape = CircleShape)

                    )
                    Text("My Name is Anil kumar ", fontSize = 30.sp,
                        modifier = Modifier.padding(horizontal = 8.dp,).padding(top = 5.dp))
                }
            }
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.Gray,
                    contentColor = Color.White
                )
            ) {
                Row(

                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.myphoto),
                        contentDescription = "My photo",
                        modifier = Modifier.clip(shape = CircleShape)

                    )
                    Text("My Name is Anil kumar ", fontSize = 30.sp,
                        modifier = Modifier.padding(horizontal = 8.dp,).padding(top = 5.dp))
                }
            }
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.Gray,
                    contentColor = Color.White
                )
            ) {
                Row(

                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.myphoto),
                        contentDescription = "My photo",
                        modifier = Modifier.clip(shape = CircleShape)

                    )
                    Text("My Name is Anil kumar ", fontSize = 30.sp,
                        modifier = Modifier.padding(horizontal = 8.dp,).padding(top = 5.dp))
                }
            }
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.Gray,
                    contentColor = Color.White
                )
            ) {
                Row(

                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.myphoto),
                        contentDescription = "My photo",
                        modifier = Modifier.clip(shape = CircleShape)

                    )
                    Text("My Name is Anil kumar ", fontSize = 30.sp,
                        modifier = Modifier.padding(horizontal = 8.dp,).padding(top = 5.dp))
                }
            }
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.Gray,
                    contentColor = Color.White
                )
            ) {
                Row(

                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.myphoto),
                        contentDescription = "My photo",
                        modifier = Modifier.clip(shape = CircleShape)

                    )
                    Text("My Name is Anil kumar ", fontSize = 30.sp,
                        modifier = Modifier.padding(horizontal = 8.dp,).padding(top = 5.dp))
                }
            }
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.Gray,
                    contentColor = Color.White
                )
            ) {
                Row(

                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.myphoto),
                        contentDescription = "My photo",
                        modifier = Modifier.clip(shape = CircleShape)

                    )
                    Text("My Name is Anil kumar ", fontSize = 30.sp,
                        modifier = Modifier.padding(horizontal = 8.dp,).padding(top = 5.dp))
                }
            }
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.Gray,
                    contentColor = Color.White
                )
            ) {
                Row(

                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.myphoto),
                        contentDescription = "My photo",
                        modifier = Modifier.clip(shape = CircleShape)

                    )
                    Text("My Name is Anil kumar ", fontSize = 30.sp,
                        modifier = Modifier.padding(horizontal = 8.dp,).padding(top = 5.dp))
                }
            }


        }
    }







}
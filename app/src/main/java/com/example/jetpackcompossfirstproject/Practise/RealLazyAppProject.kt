package com.example.jetpackcompossfirstproject.Practise

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.jetpackcompossfirstproject.R
import com.example.jetpackcompossfirstproject.ui.theme.DarkYellow
import com.example.jetpackcompossfirstproject.ui.theme.MyOrange

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MyLazyRealApp() {

    val context = LocalContext.current
    Scaffold(
        topBar = {
            TopAppBar(


                title = {
                    Text(
                        "Neat Roots", color = Color.White,
                        fontFamily = androidx.compose.ui.text.font.FontFamily.Serif,
                        fontWeight = FontWeight.Bold,

                        )
                },
                navigationIcon = {
                    Icon(
                        imageVector = Icons.Default.Menu,
                        contentDescription = "Menu Icon",
                        modifier = Modifier
                            .padding(horizontal = 8.dp)
                            .size(28.dp)
                    )
                },
                actions = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search Icon",
                        modifier = Modifier
                            .padding(horizontal = 8.dp)
                            .size(28.dp)
                            .clickable(onClick = {
                                Toast.makeText(
                                    context,
                                    "Search Clicked",
                                    Toast.LENGTH_SHORT
                                ).show()
                            })
                    )
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "Person Icon",
                        modifier = Modifier
                            .padding(horizontal = 8.dp)
                            .size(28.dp)
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.DarkGray,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White,
                    actionIconContentColor = Color.White
                ),

                )
        },
        bottomBar = {
            NavigationBar(
                containerColor = Color.DarkGray,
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
                    label = { Text(text = "Home") },
                    colors = NavigationBarItemDefaults.colors(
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
                    label = { Text(text = "Search") },
                    colors = NavigationBarItemDefaults.colors(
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
                    label = { Text(text = "Profile") },
                    colors = NavigationBarItemDefaults.colors(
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
                containerColor = Color.DarkGray,
                contentColor = Color.White

            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add Icon"
                )
            }
        },


        ) { innerPadding ->

        val myproducts = listOf(
            products(
                "Earpods",
                "this is very cool earpods and very high quelty earpods",
                R.drawable.airpods,
                3000.0
            ),
            products(
                "Iphone 17 ProMax",
                "this is very cool phone and very high quelty phone",
                R.drawable.appleiphone,
                18000.0
            ),
            products(
                "Ps5 consol game",
                "this is very cool phone and very high quelty phone",
                R.drawable.games,
                15000.0
            ),
            products(
                "Ceamra",
                "this is very cool phone and very high quelty phone",
                R.drawable.cemra,
                150.0
            ),
            products(
                "Face cream",
                "this is very cool phone and very high quelty phone",
                R.drawable.cream,
                10.0
            ),
            products(
                "Man T-shirt",
                "this is very cool phone and very high quelty phone",
                R.drawable.tshirt,
                5.0
            ),
            products(
                "Beer",
                "this is very cool phone and very high quelty phone",
                R.drawable.beer,
                60.0
            ),
            products(
                "Cocka Cola Drink",
                "this is very cool phone and very high quelty phone",
                R.drawable.drink,
                15.0
            ),


            )

        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)
                .background(Color.White),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(myproducts) { product ->
                MyProductCard(product)

            }

        }


    }

}

@Composable
fun MyProductCard(products: products) {

    Box(
        modifier = Modifier.fillMaxSize().background(Color.White)
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(5.dp),
            shape = RoundedCornerShape(12.dp),
            colors =CardDefaults.cardColors(
                containerColor = Color.White,
                contentColor = Color.Black
            )
                ,
            elevation = CardDefaults.cardElevation(
                defaultElevation = 10.dp
            )

        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(5.dp)
                    .background(Color.White, shape = RoundedCornerShape(12.dp))

            ) {

                Image(
                    painter =
                        painterResource(products.Image),
                    contentDescription = "Airpods Image",
                    modifier = Modifier
                        .width(130.dp).height(170.dp).padding(top = 10.dp)
                        .background(Color.White, shape = RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop

                )
                Spacer(modifier = Modifier.width(10.dp))

                Column() {
                    Text(
                        products.name,
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.Black,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(3.dp))

                    Text(
                        products.Description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.Black
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        products.Price.toString(),
                        fontSize = 16.sp,
                        color = Color.Magenta
                    )
                    Spacer(modifier = Modifier.height(3.dp))

                        Button(
                            onClick = {},
                            enabled = true,
                            modifier = Modifier.padding(16.dp).padding(horizontal = 25.dp)
                                .width(150.dp).height(35.dp),
                            shape = RoundedCornerShape(13.dp),
                            colors = ButtonDefaults.buttonColors(
                                contentColor = Color.White,
                                containerColor = DarkYellow
                            ),
                            elevation = ButtonDefaults.buttonElevation(
                                defaultElevation = 4.dp
                            )
                        ) {
                            Text("Add to Cart",
                                fontSize = 14.sp,
                                textAlign = TextAlign.Center )

                        }

                }
            }


        }
    }
}

data class products( // Data Ko store karne liye create kiya hai

    val name: String,
    val Description: String,
    val Image: Int,
    val Price: Double,
    val Button : String = "Add to Cart"


)
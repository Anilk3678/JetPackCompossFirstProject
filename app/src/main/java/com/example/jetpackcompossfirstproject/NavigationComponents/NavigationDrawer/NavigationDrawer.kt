package com.example.jetpackcompossfirstproject.NavigationComponents.NavigationDrawer

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.DrawerDefaults
import androidx.compose.material.Scaffold
import androidx.compose.material.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemColors
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.jetpackcompossfirstproject.NavigationComponents.HomeScreen
import com.example.jetpackcompossfirstproject.NavigationComponents.Routes
import com.example.jetpackcompossfirstproject.R
import kotlinx.coroutines.handleCoroutineException
import kotlinx.coroutines.launch

//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MyNavigationDrawer(content: @Composable (PaddingValues) -> Unit) {

    val lightBlue = Color(0xFF6474F1)

   // val navController = rememberNavController()
    val scope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)

    ModalNavigationDrawer(
        drawerContent = {
            ModalDrawerSheet(

            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp)
                        .verticalScroll(rememberScrollState())
                ) {
                    Spacer(Modifier.height(12.dp))
                    Image(painter =
                        painterResource(R.drawable.myphoto),
                        contentDescription = "My Photo",
                        contentScale = ContentScale.Inside,
                        modifier = Modifier
                            .size(70.dp)
                            .clip(CircleShape)
                    )
                    Spacer(Modifier.height(12.dp))
                    Text("Anil kumar",
                        fontSize = 20.sp,
                        fontFamily = FontFamily.Serif,
                        color = Color.Black
                    )
                    Text("anild3678@gmail.com",
                        fontSize = 12.sp,
                        fontFamily = FontFamily.Serif
                    )
                    Spacer(Modifier.height(12.dp))
                    HorizontalDivider()
                    Spacer(Modifier.height(12.dp))

                    NavigationDrawerItem(
                        label = {Text("My File", fontSize = 18.sp)},
                        selected = false,
                        onClick = {},
                        icon = {
                            Icon(
                                painter =
                                    painterResource(R.drawable.file),
                                contentDescription = "File icon",
                                modifier = Modifier
                                    .size(35.dp),
                                tint = lightBlue

                            )
                        },
                        colors = NavigationDrawerItemDefaults.colors(
                            selectedContainerColor = lightBlue,
                            selectedTextColor = lightBlue,


                        )
                    )
                    NavigationDrawerItem(
                        label = {Text("Shared with me", fontSize = 18.sp)},
                        selected = false,
                        onClick = {},
                        icon = {
                            Icon(imageVector =
                                Icons.Rounded.Share,
                                contentDescription = "Shared icon",
                                modifier = Modifier
                                    .size(35.dp),
                                tint = lightBlue)
                        }

                    )
                    NavigationDrawerItem(
                        label = {Text("Starred", fontSize = 18.sp)},
                        selected = false,
                        onClick = {},
                        icon = {
                            Icon(imageVector =
                                Icons.Rounded.Star,
                                contentDescription = "Star icon",
                                modifier = Modifier
                                    .size(35.dp),
                                tint = lightBlue)
                        }
                    )
                    NavigationDrawerItem(
                        label = {Text("Recent", fontSize = 18.sp)},
                        selected = false,
                        onClick = {},
                        icon = {
                            Icon(imageVector =
                                Icons.Default.CheckCircle,
                                contentDescription = "Recent icon",
                                modifier = Modifier
                                    .size(35.dp),
                                tint = lightBlue)
                        }
                    )
                    NavigationDrawerItem(
                        label = {Text("Offline", fontSize = 18.sp)},
                        selected = false,
                        onClick = {},
                        icon = {
                            Icon(imageVector =
                                Icons.Default.AddCircle,
                                contentDescription = "Offline icon",
                                modifier = Modifier
                                    .size(35.dp),
                                tint = lightBlue)
                        }
                    )
                    NavigationDrawerItem(
                        label = {Text("Upload", fontSize = 18.sp)},
                        selected = false,
                        onClick = {},
                        icon = {
                            Icon(imageVector =
                                Icons.Default.Done,
                                contentDescription = "Upload icon",
                                modifier = Modifier
                                    .size(35.dp),
                                tint = lightBlue)
                        }
                    )
                    NavigationDrawerItem(
                        label = {Text("Backup", fontSize = 18.sp)},
                        selected = false,
                        onClick = {},
                        icon = {
                            Icon(imageVector =
                                Icons.Default.Settings,
                                contentDescription = "Backup icon",
                                modifier = Modifier
                                    .size(35.dp),
                                tint = lightBlue)
                        }
                    )


                }

            }

        },
        drawerState = drawerState
    ) {
        Box(modifier =
            Modifier.fillMaxSize(), contentAlignment = Alignment.Center
        ){
            IconButton(onClick = {
                scope.launch {
                    drawerState.open()
                }
            }) {
                Icon(imageVector = Icons.Default.Menu,
                    contentDescription = "Menu Icon")
            }
        }
//        Scaffold(modifier = Modifier.size(100.dp).padding(top = 20.dp),
//            topBar = {
//                TopAppBar(
//                    title = {Text("")},
//                    navigationIcon = {
//                        IconButton(onClick = {
//                            scope.launch {
//                                drawerState.open()
//                            }
//                        }) {
//                            Icon(imageVector = Icons.Default.Menu,
//                                contentDescription = "Menu Icon")
//                        }
//                    }
//                )
//            }
//        ) {innerPadding ->
//            content(innerPadding)
//
//        }
    }

}








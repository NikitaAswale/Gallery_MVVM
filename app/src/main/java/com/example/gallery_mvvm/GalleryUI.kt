package com.example.gallery_mvvm

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage

@Composable
fun GalleryUI(viewModel: PostViewModel = viewModel()){
    val photos by viewModel.photos.collectAsState()
    Box(modifier = Modifier.fillMaxSize()){
        Column(Modifier.padding(12.dp)) {
            Top()
            Middle(photos)
        }
        Bottom()
    }
}

//TOP
@Composable
fun Top(){
    Row(Modifier.fillMaxWidth().padding(20.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween)
    {
        Icon(Icons.Default.Menu, contentDescription = "",
            Modifier.size(30.dp), Color(0xFFB7410E))

        Spacer(Modifier.width(20.dp))

        Text("The Gallery",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFB7410E)
        )

        Row(Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically)
        {
            Icon(Icons.Default.Search, contentDescription = "",
                Modifier.size(30.dp), Color(0xFFB7410E))
        }
    }
}

//Middle part
@Composable
fun Middle(photos: List<Photos>) {

    Column(modifier = Modifier.fillMaxWidth().padding(top = 20.dp, start = 12.dp, end = 12.dp)) {

        Text(
            "CURATED COLLECTION",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFE2725B)
        )

        Text(
            "Gallery List",
            fontSize = 38.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        )
        {
            Button(
                onClick = {},
                Modifier, colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFDBAC)),
                elevation = ButtonDefaults.buttonElevation(4.dp)
            )
            {
                Text(
                    "Filter By Date",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Normal,
                    color = Color.Black
                )
            }

            Button(
                onClick = {},
                Modifier, colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFCC5500)),
                elevation = ButtonDefaults.buttonElevation(4.dp)
            )
            {
                Text(
                    "Add New Entry",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Normal,
                    color = Color.White
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        LazyColumn() {
            items(photos){photo->

                Card(elevation = CardDefaults.cardElevation(4.dp))
                {
                    Column(Modifier.padding(12.dp))
                    {
//                        Image(
//                            painter = painterResource(photo.url),
//                            contentDescription = "",
//                            modifier = Modifier.fillMaxWidth()
//                        )
                        AsyncImage(
                            model = photo.url,
                            contentDescription = "My Image"
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = photo.title,
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp,
                            color = Color.Black
                        )

                        Text(
                            text = photo.title,
                            fontWeight = FontWeight.Normal,
                            fontSize = 16.sp,
                            color = Color.Gray
                        )

                        Spacer(Modifier.height(8.dp))


                        Row(Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically)
                        {
                            Icon(Icons.Default.AccountCircle, contentDescription = "", Modifier.size(25.dp))
                            Icon(
                                Icons.Default.ArrowForward, contentDescription = "",
                                tint = Color.Red,
                                modifier = Modifier.background(Color.Cyan, RoundedCornerShape(10.dp))
                            .padding( 4.dp).size(25.dp),
                            )
                        }
                    }
                }
                Spacer(Modifier.height(20.dp))

            }

        }

    }
}

    //Bottom Navigation
@Composable
fun Bottom() {
    Row(
        modifier = Modifier.fillMaxSize(),
        verticalAlignment = Alignment.Bottom
    ) {

        Row(
            Modifier.fillMaxWidth().background(Color.White),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.Bottom
        )
        {
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(10.dp)
                    .background(color = Color.Cyan, shape = RoundedCornerShape(8.dp))
                    .padding(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 4.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Menu, contentDescription = "",
                    tint = Color(0xFFB7410E),
                    )
                Text(
                    "DISCOVER",
                    fontSize = 12.sp,
                    color = Color(0xFFE2725B)
                )
            }

            Column(
                Modifier,
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    Icons.Default.Search, contentDescription = "",
                    modifier = Modifier.size(25.dp),
                    tint = Color.Gray
                )
                Text(
                    "SEARCH",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
            Column(
                Modifier,
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    Icons.Default.Settings, contentDescription = "",
                    modifier = Modifier.size(25.dp),
                    tint = Color.Gray
                )
                Text(
                    "SETTING",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }

            Column(
                Modifier,
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    Icons.Default.Notifications, contentDescription = "",
                    modifier = Modifier.size(25.dp),
                    tint = Color.Gray
                )
                Text(
                    "DISCOVER",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
        }

    }
}
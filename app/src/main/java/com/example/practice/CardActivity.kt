package com.example.practice

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.practice.ui.theme.Green

class CardActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CardBody()
        }
    }
}
@Composable
fun CardBody() {
    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Green)
        )
        {

            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.Start

            ) {

                Column(
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.Start

                ) {

                    Text(
                        "Card",
                        style = TextStyle(
                            fontWeight = FontWeight.Bold,
                            fontSize =40.sp,
                            color = Color.White
                        ),
                        modifier = Modifier
                            .padding(start = 10.dp, top = 50.dp)
                    )


                    Text(
                        "Simple and easy to use app ",
                        style = TextStyle(
                            fontSize = 20.sp,
                            color = Color.White
                        ),

                        modifier = Modifier
                            .padding(top=10.dp, start = 10.dp)
                    )
                }
                Image(
                    painter = painterResource(R.drawable.cat),
                    contentDescription = null,
                    modifier = Modifier
                        .height(100.dp)
                        .width(100.dp)
                        .padding(start = 20.dp, top = 20.dp)
                        .clip(shape = CircleShape),
                    contentScale = ContentScale.Crop
                )
            }
            Spacer(
                modifier = Modifier
                    .height(20.dp)
            )
                Row {
                    Card (
                        modifier = Modifier
                            .height(150.dp)
                            .weight(1f)
                            .padding(start = 20.dp)
                            ){
                        Column (
                            modifier = Modifier
                                .fillMaxSize(),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally

                        ){
                            Image(
                                painter = painterResource(R.drawable.img),
                                contentDescription = null,
                                modifier = Modifier
                                    .size(70.dp)
                                    .padding(start = 10.dp)
                            )
                            Text("Text",
                                style = TextStyle(
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 20.sp
                                ),
                                modifier = Modifier
                                    .padding(start = 15.dp)
                            )

                        }
                    }
                    Spacer(
                        modifier = Modifier.width(20.dp)
                    )
                    Card (
                        modifier = Modifier
                            .height(150.dp)
                            .weight(1f)
                            .padding(end = 20.dp)
                    ){
                        Column (
                            modifier = Modifier
                                .fillMaxSize(),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally

                        ){
                            Image(
                                painter = painterResource(R.drawable.img_1),
                                contentDescription = null,
                                modifier = Modifier
                                    .size(70.dp)
                                    .padding(start = 10.dp)
                            )
                            Text("Address",
                                style = TextStyle(
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 20.sp
                                ),
                                modifier = Modifier
                                    .padding(start = 15.dp)
                            )
                        }
                    }
                }
                Spacer(
                    modifier = Modifier.height(20.dp)
                )
                Row {
                    Card (
                        modifier = Modifier
                            .height(150.dp)
                            .weight(1f)
                            .padding(start =  20.dp)
                    ){
                        Column (
                            modifier = Modifier
                                .fillMaxSize(),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally

                        ){
                            Image(
                                painter = painterResource(R.drawable.img_2),
                                contentDescription = null,
                                modifier = Modifier
                                    .size(70.dp)
                                    .padding(start = 10.dp)
                            )
                            Text("Character",
                                style = TextStyle(
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 20.sp
                                ),
                                modifier = Modifier
                                    .padding(start = 15.dp)
                            )
                        }
                    }
                    Spacer(
                        modifier = Modifier.width(20.dp)
                    )
                    Card (
                        modifier = Modifier
                            .height(150.dp)
                            .weight(1f)
                            .padding(end = 20.dp)
                    ){
                        Column (
                            modifier = Modifier
                                .fillMaxSize(),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally

                        ){
                            Image(
                                painter = painterResource(R.drawable.img_3),
                                contentDescription = null,
                                modifier = Modifier
                                    .size(70.dp)
                                    .padding(start = 10.dp)
                            )
                            Text("Bank Card",
                                style = TextStyle(
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 20.sp
                                ),
                                modifier = Modifier
                                    .padding(start = 15.dp)
                            )
                        }
                    }

                }
            Spacer(
                modifier = Modifier.height(20.dp)
            )
            Row {
                Card (
                    modifier = Modifier
                        .height(150.dp)
                        .weight(1f)
                        .padding(start = 20.dp)
                ){
                    Column (
                        modifier = Modifier
                            .fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally

                    ){
                        Image(
                            painter = painterResource(R.drawable.img_4),
                            contentDescription = null,
                            modifier = Modifier
                                .size(70.dp)
                                .padding(start = 10.dp)
                        )
                        Text("Password",
                            style = TextStyle(
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp
                            ),
                            modifier = Modifier
                                .padding(start = 15.dp)
                        )
                    }
                }
                Spacer(
                    modifier = Modifier.width(20.dp)
                )
                Card (
                    modifier = Modifier
                        .height(150.dp)
                        .weight(1f)
                        .padding(end = 20.dp)
                ){
                    Column (
                        modifier = Modifier
                            .fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally

                    ){
                        Image(
                            painter = painterResource(R.drawable.img_5),
                            contentDescription = null,
                            modifier = Modifier
                                .size(70.dp)
                                .padding(start = 10.dp)
                        )
                        Text("Logistics",
                            style = TextStyle(
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp
                            ),
                            modifier = Modifier
                                .padding(start = 15.dp)
                        )
                    }
                }
            }
            Spacer(
                modifier = Modifier.height(20.dp)
            )
            Row {

                Card (
                    modifier = Modifier
                        .height(100.dp)
                        .weight(1f)
                        .padding(start = 20.dp, end = 20.dp)
                ){

                }
            }

        }
    }
}

@Preview
 @Composable
fun previewCardBody(){
      CardBody()
}


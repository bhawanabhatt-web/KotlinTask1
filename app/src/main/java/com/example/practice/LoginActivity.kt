package com.example.practice

import android.R
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.practice.ui.theme.PracticeTheme
import com.example.practice.ui.theme.blue

class LoginActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LoginBody()
        }
    }
}

@Composable
fun LoginBody(){
    Scaffold { padding->
        Column (
            modifier = Modifier
                .padding()
                .fillMaxSize()

        ){
            Spacer(modifier = Modifier.height(60.dp))
            Text("Sign in",
                modifier = Modifier.fillMaxWidth(),
                style = TextStyle(
                    fontWeight = FontWeight.Bold,
                    fontSize = 25.sp,
                    color = blue,
                    textAlign = TextAlign.Center

                )
            )
            Text("It was job finder app , please login first.",
                modifier = Modifier.fillMaxWidth().padding(top = 10.dp),
                style = TextStyle(
                    fontSize = 15.sp,
                    textAlign = TextAlign.Center,
                    color= Color.Gray.copy(0.5f)
                )
            )

            Spacer(modifier = Modifier.height(10.dp))

            Row(modifier = Modifier.fillMaxWidth())
            {
                Card (
                    modifier = Modifier.fillMaxWidth()

                ){

                }
            }



        }
    }
}

@Preview
@Composable
fun LoginPreview() {
    LoginBody()
}
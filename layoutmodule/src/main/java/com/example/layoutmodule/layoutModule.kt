package com.example.layoutmodule

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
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
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.layoutmodule.ui.theme.Lab5Theme
class LayoutModule : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab5Theme {
                LayoutProject()
            }
        }
    }
}
@Composable
fun LayoutProject() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {


        Box(
            modifier = Modifier
                .background(Color.Red)
                .padding(horizontal = 40.dp, vertical = 20.dp)
        ) {
            Text(
                text = "Hello",
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(20.dp))


        Box(
            modifier = Modifier
                .background(Color.Red)
                .padding(horizontal = 20.dp, vertical = 8.dp)
        ) {
            Text(
                text = "Android",
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(10.dp))


        Box(
            modifier = Modifier
                .background(Color.Red)
                .padding(horizontal = 20.dp, vertical = 8.dp)
        ) {
            Text(
                text = "Kotlin",
                color = Color.White
            )
        }
    }
}
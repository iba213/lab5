package com.example.radiomodule

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.radiomodule.ui.theme.Lab5Theme

class radioModule : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab5Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    RadioButtonsProject4(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun RadioButtonsProject4(modifier: Modifier = Modifier) {

    // Background color state
    val backgroundColor = remember { mutableStateOf(Color.White) }

    // Selected radio button index
    val selectedOptionIndex = remember { mutableStateOf(0) }

    // Labels
    val colorOptions = listOf("Red", "Green", "Yellow", "Gray")

    // Actual Color values
    val colorValues = listOf(
        Color.Red,
        Color.Green,
        Color.Yellow,
        Color.Gray
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(backgroundColor.value),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(60.dp))

        Text(
            text = "Select a Color:",
            fontSize = 24.sp,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Radio Buttons
        Column {
            colorOptions.forEachIndexed { index, colorName ->

                Row(verticalAlignment = Alignment.CenterVertically) {

                    RadioButton(
                        selected = index == selectedOptionIndex.value,
                        onClick = {
                            selectedOptionIndex.value = index
                        }
                    )

                    Text(
                        text = colorName,
                        fontSize = 20.sp,
                        color = Color.Black
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = {
                backgroundColor.value =
                    colorValues[selectedOptionIndex.value]
            }
        ) {
            Text("Change Background Color")
        }
    }
}
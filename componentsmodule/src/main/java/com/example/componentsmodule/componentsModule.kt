package com.example.componentsmodule

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.componentsmodule.ui.theme.Lab5Theme
import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class ComponentsModule : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MagicProject()
        }
    }
}

@Composable
fun MagicProject() {

    var userInput by remember { mutableStateOf("") }
    var savedInput by remember { mutableStateOf("") }
    var magicDone by remember { mutableStateOf(false) }

    val buttonColor = if (magicDone) Color.Green else Color.Red
    val buttonText = if (magicDone) "Magic Done" else "Do Your Magic"
    val imageRes =
        if (magicDone) R.drawable.second_image
        else R.drawable.first_image

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // IMAGE
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = null,
            modifier = Modifier.size(200.dp)
        )

        Spacer(modifier = Modifier.height(30.dp))

        // HELLO COMPOSE (after magic)
        if (magicDone) {
            Box(
                modifier = Modifier
                    .background(Color.Red)
                    .padding(horizontal = 20.dp, vertical = 8.dp)
            ) {
                Text("Hello Compose", color = Color.White)
            }

            Spacer(modifier = Modifier.height(20.dp))
        }

        // BUTTON
        Button(
            onClick = {
                if (!magicDone) {
                    savedInput = userInput
                    userInput = ""
                } else {
                    savedInput = ""
                }
                magicDone = !magicDone
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = buttonColor
            ),
            shape = RoundedCornerShape(50),
            modifier = Modifier
                .width(220.dp)
                .height(55.dp)
        ) {
            Text(buttonText, color = Color.White)
        }

        Spacer(modifier = Modifier.height(30.dp))

        // TEXTFIELD (NOW BELOW BUTTON)
        TextField(
            value = userInput,
            onValueChange = { userInput = it },
            label = { Text("Enter Number") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(0.8f)
        )

        Spacer(modifier = Modifier.height(30.dp))

        // RESULT LABEL (ALWAYS VISIBLE)
        Box(
            modifier = Modifier
                .background(Color.Red)
                .padding(horizontal = 15.dp, vertical = 6.dp)
        ) {
            Text("Result:", color = Color.Black)
        }

        Spacer(modifier = Modifier.height(10.dp))

        // SHOW RESULT AFTER CLICK
        if (savedInput.isNotEmpty()) {
            Box(
                modifier = Modifier
                    .background(Color.Red)
                    .padding(horizontal = 15.dp, vertical = 6.dp)
            ) {
                Text(savedInput, color = Color.White)
            }
        }
    }
}
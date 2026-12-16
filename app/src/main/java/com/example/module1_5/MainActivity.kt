package com.example.module1_5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Hello(null)
        }
    }
}

@Composable
fun Hello(name: String?) {
    Text(
        text = if (name == null) {
            "имя не задано"
        } else {
            "привет, $name"
        }
    )
}

@Preview(
    showSystemUi = true,
    device = "spec:width=411dp,height=891dp"
)
@Composable
fun Portrait() {
    Hello("aaaaa")
}

@Preview(
    showSystemUi = true,
    device = "spec:width=891dp,height=411dp"
)
@Composable
fun Landscape() {
    Hello("bbbbb")
}

@Preview(
    showSystemUi = true,
    device = "spec:width=200dp,height=200dp,isRound=true"
)
@Composable
fun Round() {
    Box(
        modifier = Modifier.fillMaxSize().background(Color.Yellow),
        contentAlignment = Alignment.Center
    ) {
        Hello("ccccc")
    }
}

package com.example.module1_5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.style.TextIndent
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            TextPreview1()
        }
    }
}


// 1-2 number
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
    device = "spec:width=360dp,height=640dp"
)
@Composable
fun Portrait() {
    Hello("aaaaa")
}

@Preview(
    showSystemUi = true,
    device = "spec:width=640dp,height=360dp"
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
        modifier = Modifier.fillMaxSize().background(Color.Yellow)
    ) {
        Hello("ccccc")
    }
}


// 1
@Preview(showSystemUi = true)
@Composable
fun TextPreview1() {
    Text(
        text = stringResource(R.string.aaaa),
        color = Color.Green,
        fontSize = 16.sp,
        fontStyle = FontStyle.Italic,
        textAlign = TextAlign.Center
    )
}

// 2
@Preview(showSystemUi = true)
@Composable
fun TextPreview2() {
    Text(
        text = stringResource(R.string.aaaa),
        maxLines = 1,
        overflow = TextOverflow.Ellipsis
    )
}

// 3
@Preview(showSystemUi = true)
@Composable
fun TextPreview3() {
    Text(
        text = stringResource(R.string.aaaa),
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Green),
        color = Color.Black,
        fontSize = 24.sp,
        textDecoration = TextDecoration.Underline,
        style = TextStyle(
            textIndent = TextIndent(firstLine = 48.sp)
        )
    )
}

// 4 number
@Composable
fun MyButton() {
    Button(
        onClick = {},
        modifier = Modifier
            .fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(2.dp, Color.Gray),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 4.dp
        ),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.LightGray,
            contentColor = Color.Black
        )
    ) {
        Text(text = "нажми на меня")
    }
}

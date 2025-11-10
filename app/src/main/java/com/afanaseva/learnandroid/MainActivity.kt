package com.afanaseva.learnandroid

import android.app.Notification
import android.graphics.Paint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.afanaseva.learnandroid.ui.theme.LearnAndroidTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Text(
//                modifier = Modifier.padding(start = 30.dp, top = 16.dp, end = 25.dp, bottom = 32.dp)
//                    .background(color = Color.Red),
                modifier = Modifier
                    .border(
                        border = BorderStroke(2.dp, Color.Black),
                        shape = CutCornerShape(20.dp)
//                        shape = CutCorner(8.dp)
                    )
                    .background(color = Color.Red)
                    .padding(start = 30.dp, top = 16.dp, end = 25.dp, bottom = 32.dp),
//                    .width(60.dp),

                text = "Hello world",
                fontWeight = FontWeight.Bold,
                color = Color.White,
                fontSize = 50.sp,
//                fontStyle = FontStyle.Italic (подругому сделала но работает )
                fontFamily = FontFamily.Cursive
            )
        }
//        println("Hello World!")
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    LearnAndroidTheme {
        Greeting("Android")
    }
}
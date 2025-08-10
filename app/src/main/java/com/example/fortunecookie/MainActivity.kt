package com.example.fortunecookie

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fortunecookie.ui.theme.FortuneCookieTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FortuneCookieTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    FortuneCookieApp(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun FortuneCookieApp(modifier: Modifier = Modifier) {
    val quotes = listOf(
        "Believe you can and you're halfway there.",
        "Your limitation—it's only your imagination.",
        "Push yourself, because no one else is going to do it for you.",
        "Great things never come from comfort zones.",
        "Dream it. Wish it. Do it.",
        "Success doesn't just find you. You have to go out and get it.",
        "The harder you work for something, the greater you'll feel when you achieve it."
    )
    var revealed by remember { mutableStateOf(false) }
    var fortune by remember { mutableStateOf("") }

    Box(
        modifier = modifier
            .fillMaxSize()
            .clickable {
                if (!revealed) {
                    fortune = quotes[Random.nextInt(quotes.size)]
                    revealed = true
                } else {
                    revealed = false
                    fortune = ""
                }
            },
        contentAlignment = Alignment.Center
    ) {
//        Image(
//            painter = painterResource(id = R.drawable.fortune_cookies),
//            contentDescription = "Fortune cookie background",
//            modifier = Modifier.fillMaxSize(),
//            alpha = 0.2f // faded background
//        )
        Text(
            text = if (revealed) fortune else "Tap to reveal your fortune",
            style = androidx.compose.material3.MaterialTheme.typography.headlineMedium,
            fontSize = 24.sp,
//            color = androidx.compose.ui.graphics.Color(0xFFB87333), // visually appealing bronze/gold
            textAlign = TextAlign.Center,
            modifier = Modifier
                .padding(32.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun FortuneCookiePreview() {
    FortuneCookieTheme {
        FortuneCookieApp()
    }
}
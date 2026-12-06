package com.example.a9days

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.a9days.model.Day
import com.example.a9days.ui.theme._9daysTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            _9daysTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Composable
fun DayItem(
    day: Day,
    modifier: Modifier = Modifier
) {
    Card(modifier = modifier) {
        Column(modifier = modifier) {
            Text(
                text = stringResource(day.day)
            )

            Image(
                painter = painterResource(day.image),
                contentDescription = stringResource(day.description)
            )

            Text(
                text = stringResource(day.description)
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    _9daysTheme {
        Greeting("Android")
    }
}
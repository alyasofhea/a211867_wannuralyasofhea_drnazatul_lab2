package com.example.a211867_wannuralyasofhea_drnazatul_lab2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                HomeScreen()
            }
        }
    }
}

@Composable
fun HomeScreen() {
    var name by remember { mutableStateOf("") }
    var greeting by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7FFF7))
            .padding(16.dp)
    ) {

        // top bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("⚙️", fontSize = 20.sp)
            Text("Sanvello", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Text("🔄", fontSize = 20.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // INPUT SECTION
        TextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Enter your name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                greeting = "Welcome back, $name 😊"
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Submit")
        }

        Spacer(modifier = Modifier.height(8.dp))

        if (greeting.isNotEmpty()) {
            Text(
                text = greeting,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // stats
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color(0xFFA5D6A7))
                    .padding(16.dp)
            ) {
                Column {
                    Text("Daily Goals")
                    Text("0%", fontSize = 28.sp, fontWeight = FontWeight.Bold)
                    Text("0 of 3")
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color(0xFFCE93D8))
                    .padding(16.dp)
            ) {
                Column {
                    Text("Mood Streak")
                    Text("0", fontSize = 28.sp, fontWeight = FontWeight.Bold)
                    Text("days in a row")
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // reminder card
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(Color(0xFFFFE0B2))
                .padding(16.dp)
        ) {
            Column {
                Text("Reminder", fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Take a breath. You’ve done enough today.")
                Spacer(modifier = Modifier.height(12.dp))
                Row {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color.White)
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text("Journal")
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color.White)
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text("Share")
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // daily goals title
        Text("Daily Goals", fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(12.dp))

        // goals row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            GoalItem("Mood", Color(0xFFA5D6A7))
            GoalItem("Gratitude", Color(0xFFFFCDD2))
            GoalItem("Sleep", Color(0xFFCE93D8))
        }

        // Image section has been removed from here
    }
}

@Composable
fun GoalItem(title: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(80.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(color),
            contentAlignment = Alignment.Center
        ) {
            Text("😊", fontSize = 24.sp)
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(title)
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewHomeScreen() {
    MaterialTheme {
        HomeScreen()
    }
}
package com.example.ca1ab

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ca1ab.ui.theme.Ca1abTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            home()
        }
    }
}

@Composable
fun home() {

    var expanded by remember { mutableStateOf(false) }
    var selected by remember { mutableStateOf("All") }
    LazyColumn(
        modifier = Modifier.padding(16.dp)
    ) {
        item {
            Text(
                text = "Category: $selected",
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { expanded = true }
                    .padding(16.dp)
            )

            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                DropdownMenuItem(
                    text = { Text("Android") },
                    onClick = {
                        selected = "Android"
                        expanded = false
                    }
                )
                DropdownMenuItem(
                    text = { Text("CSE subject") },
                    onClick = {
                        selected = "CSE subject"
                        expanded = false
                    }
                )
            }
        }

        item {
            Spacer(modifier = Modifier.height(16.dp))
            Text("Featured Technologies:")
            Spacer(modifier = Modifier.height(16.dp))
        }
        item {

            Spacer(modifier = Modifier.height(16.dp))

            // Row 1
            Row(modifier = Modifier.fillMaxWidth()) {

                if (selected == "Select Category >" || selected == "CSE subject") {
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .padding(8.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("Java")
                            Spacer(modifier = Modifier.height(8.dp))

                            var rating by remember { mutableStateOf(3) }

                            Row {
                                for (i in 1..5) {
                                    Icon(
                                        imageVector = Icons.Default.Star,
                                        contentDescription = "",
                                        tint = if (i <= rating) Color.Yellow else Color.Gray,
                                        modifier = Modifier
                                            .size(30.dp)
                                            .clickable { rating = i }
                                    )
                                }
                            }
                        }
                    }
                }

                if (selected == "Select Category >" || selected == "Android") {
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .padding(8.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("Android")
                            Spacer(modifier = Modifier.height(8.dp))

                            var rating by remember { mutableStateOf(3) }

                            Row {
                                for (i in 1..5) {
                                    Icon(
                                        imageVector = Icons.Default.Star,
                                        contentDescription = "",
                                        tint = if (i <= rating) Color.Yellow else Color.Gray,
                                        modifier = Modifier
                                            .size(30.dp)
                                            .clickable { rating = i }
                                    )
                                }
                            }
                        }
                    }
                }
            }
            Row(modifier = Modifier.fillMaxWidth()) {

                if (selected == "Select Category >" || selected == "CSE subject") {
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .padding(8.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("AI")
                            Spacer(modifier = Modifier.height(8.dp))

                            var rating by remember { mutableStateOf(3) }

                            Row {
                                for (i in 1..5) {
                                    Icon(
                                        imageVector = Icons.Default.Star,
                                        contentDescription = "",
                                        tint = if (i <= rating) Color.Yellow else Color.Gray,
                                        modifier = Modifier
                                            .size(30.dp)
                                            .clickable { rating = i }
                                    )
                                }
                            }
                        }
                    }
                }

                if (selected == "Select Category >" || selected == "Android") {
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .padding(8.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("Kotlin")
                            Spacer(modifier = Modifier.height(8.dp))

                            var rating by remember { mutableStateOf(3) }

                            Row {
                                for (i in 1..5) {
                                    Icon(
                                        imageVector = Icons.Default.Star,
                                        contentDescription = "",
                                        tint = if (i <= rating) Color.Yellow else Color.Gray,
                                        modifier = Modifier
                                            .size(30.dp)
                                            .clickable { rating = i }
                                    )
                                }
                            }
                        }
                    }
                }
            }
            Row(modifier = Modifier.fillMaxWidth()) {

                if (selected == "Select Category >" || selected == "CSE subject") {
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .padding(8.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("Cybersecurity")
                            Spacer(modifier = Modifier.height(8.dp))

                            var rating by remember { mutableStateOf(5) }

                            Row {
                                for (i in 1..5) {
                                    Icon(
                                        imageVector = Icons.Default.Star,
                                        contentDescription = "",
                                        tint = if (i <= rating) Color.Yellow else Color.Gray,
                                        modifier = Modifier
                                            .size(30.dp)
                                            .clickable { rating = i }
                                    )
                                }
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.weight(1f))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Ca1abTheme {
        home()
    }
}
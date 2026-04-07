package com.example.ca2cse225

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.ca2cse225.ui.theme.CA2cse225Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CA2cse225Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    DashboardScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

data class Course(
    val title: String,
    val instructor: String,
    var progress: Float
)

@Composable
fun DashboardScreen(modifier: Modifier = Modifier) {

    val context = LocalContext.current

    var courseList by remember {
        mutableStateOf(
            listOf(
                Course("Android", "Arun", 0.7f),
                Course("CSE225", "Arvind", 0.5f),
                Course("INT221", "Arin", 0.3f)
            )
        )
    }

    Column(modifier = modifier.fillMaxSize()) {

        LazyColumn(
            modifier = Modifier.weight(1f)
        ) {
            items(courseList) { course ->

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(10.dp)
                        .clickable {
                            Toast.makeText(
                                context,
                                course.title,
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                ) {

                    Text(text = course.title)
                    Text(text = course.instructor)

                    LinearProgressIndicator(
                        progress = {course.progress},
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }

        Button(
            onClick = {
                courseList = courseList.map {
                    it.copy(progress = 0f)
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp)
        ) {
            Text("Reset Progress")
        }
    }
}

package com.example.myfirstapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myfirstapp.ui.theme.MyFirstAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyFirstAppTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    CampusEventCard(
                        title = "AI & Technology Workshop",
                        date = "15 November 2026",
                        venue = "University Seminar Hall",
                        modifier = Modifier
                            .padding(innerPadding)
                            .padding(16.dp)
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

// Reusable Event Summary Component
@Composable
fun EventSummary(
    title: String,
    venue: String,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(text = title)
        Text(text = venue)
    }
}

// Campus Event Card
@Composable
fun CampusEventCard(
    title: String,
    date: String,
    venue: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 2.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Image(
                painter = painterResource(
                    id = R.drawable.event_workshop
                ),
                contentDescription =
                    "Students attending an AI and technology workshop",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(96.dp)
                    .clip(RoundedCornerShape(12.dp))
            )

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Text(
                    text = date,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Text(
                    text = venue,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

// Original Greeting Preview
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyFirstAppTheme {
        Greeting("Android")
    }
}

// Workshop Event Preview
@Preview(showBackground = true, name = "Workshop Event")
@Composable
fun WorkshopEventPreview() {
    MyFirstAppTheme {
        EventSummary(
            title = "AI & Technology Workshop",
            venue = "University Seminar Hall"
        )
    }
}

// Book Fair Event Preview
@Preview(showBackground = true, name = "Book Fair Event")
@Composable
fun BookFairEventPreview() {
    MyFirstAppTheme {
        EventSummary(
            title = "Annual Book Fair",
            venue = "University Main Auditorium"
        )
    }
}

// Normal Event Card Preview
@Preview(
    showBackground = true,
    widthDp = 360,
    name = "Normal Event Card"
)
@Composable
fun NormalEventCardPreview() {
    MyFirstAppTheme {
        CampusEventCard(
            title = "AI & Technology Workshop",
            date = "15 November 2026",
            venue = "University Seminar Hall",
            modifier = Modifier.padding(16.dp)
        )
    }
}

// Narrow Event Card Preview
@Preview(
    showBackground = true,
    widthDp = 280,
    name = "Narrow Event Card"
)
@Composable
fun NarrowEventCardPreview() {
    MyFirstAppTheme {
        CampusEventCard(
            title = "AI & Technology Workshop for Software Engineering Students",
            date = "15 November 2026",
            venue = "University Main Seminar Hall, Muzaffarabad",
            modifier = Modifier.padding(12.dp)
        )
    }
}

// Dark Theme Event Card Preview
@Preview(
    showBackground = true,
    uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES,
    name = "Dark Theme Event Card"
)
@Composable
fun DarkThemeEventCardPreview() {
    MyFirstAppTheme {
        CampusEventCard(
            title = "AI & Technology Workshop",
            date = "15 November 2026",
            venue = "University Seminar Hall",
            modifier = Modifier.padding(16.dp)
        )
    }
}

// Background Before Padding
@Preview(showBackground = true, name = "Background Before Padding")
@Composable
fun BackgroundBeforePaddingPreview() {
    Box(
        modifier = Modifier
            .background(Color(0xFFB2DFDB))
            .padding(16.dp)
    ) {
        Text("Background Before Padding")
    }
}

// Padding Before Background
@Preview(showBackground = true, name = "Padding Before Background")
@Composable
fun PaddingBeforeBackgroundPreview() {
    Box(
        modifier = Modifier
            .padding(16.dp)
            .background(Color(0xFFB2DFDB))
    ) {
        Text("Padding Before Background")
    }
}

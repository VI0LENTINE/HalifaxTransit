package com.example.halifaxtransit.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import com.example.halifaxtransit.ui.theme.*

@Preview
@Composable
fun RoutesScreen() {

    val routes = listOf(
        Route("1", "Spring Garden", "To Mumford Terminal"),
        Route("2", "Fairview", "To Lacewood Terminal"),
        Route("4", "Universities", "To Dal / SMU Loop"),
        Route("9", "Bayers Lake", "To Bayers Lake Park"),
        Route("29", "Cove", "To Williams Lake"),
        Route("80", "Sackville", "To Sackville Terminal")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                // Brush resource: https://developer.android.com/develop/ui/compose/graphics/draw/brush
                brush = Brush.linearGradient(
                    colors = listOf(
                        GradientBlueLight,
                        GradientBlue,
                        GradientBeige
                    )
                )
            )
            .padding(16.dp)
    ) {

        // Search Card
        Card(
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = GradientBeigeLight),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Find a Route", color = TransitNavy)
                Spacer(modifier = Modifier.height(8.dp))

                Button(
                    onClick = { /* search */ },
                    colors = ButtonDefaults.buttonColors(containerColor = GradientBlueDeep),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Search Routes", color = Color.White)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Routes List
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(routes) { route ->
                RouteCard(route)
            }
        }
    }
}

// Data
data class Route(
    val number: String,
    val name: String,
    val direction: String
)

// Card Composable
@Composable
fun RouteCard(route: Route) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = GradientBeigeLight),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // Route Badge
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(GradientBlueDeep, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = route.number,
                    color = Color.White,
                    style = MaterialTheme.typography.titleMedium
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            // Route Details
            Column {
                Text(
                    text = route.name,
                    color = TransitNavy,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = route.direction,
                    color = TransitNavy.copy(alpha = 0.7f),
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            // View Button
            Button(
                onClick = { /* TODO */ },
                colors = ButtonDefaults.buttonColors(containerColor = GradientBlueDeep)
            ) {
                Text("View", color = Color.White)
            }
        }
    }
}

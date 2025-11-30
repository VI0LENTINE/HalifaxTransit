package com.example.halifaxtransit.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.example.halifaxtransit.MainViewModel
import com.example.halifaxtransit.ui.theme.*

@Composable
fun RoutesScreen(viewModel: MainViewModel) {

    val routes by viewModel.allRoutes.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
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

        Card(
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = GradientBeigeLight),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Find a Route", color = TransitNavy)

                Spacer(modifier = Modifier.height(8.dp))

                Button(
                    onClick = { /* TODO: search */ },
                    colors = ButtonDefaults.buttonColors(containerColor = GradientBlueDeep),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Search Routes", color = Color.White)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(routes) { route ->
                RouteCard(
                    routeId = route.routeId,
                    name = route.routeName,
                    isSelected = route.isSelected,
                    onToggle = { viewModel.toggleRoute(route) }
                )
            }
        }
    }
}

@Composable
fun RouteCard(
    routeId: Int,
    name: String,
    isSelected: Boolean,
    onToggle: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = GradientBeigeLight),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onToggle() }
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(GradientBlueDeep, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = routeId.toString(),
                    color = Color.White,
                    style = MaterialTheme.typography.titleMedium
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(name, color = TransitNavy, style = MaterialTheme.typography.titleMedium)
            }

            Spacer(modifier = Modifier.weight(1f))

            Checkbox(
                checked = isSelected,
                onCheckedChange = { onToggle() }
            )
        }
    }
}

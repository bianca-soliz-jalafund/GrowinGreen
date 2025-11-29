package com.example.finalproyect.presentation.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    onNavigateToPlantSearch: () -> Unit,
    onNavigateToGarden: () -> Unit,
    onNavigateToTasks: () -> Unit,
    onNavigateToCommunity: () -> Unit,
    onNavigateToLeaderboard: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "PlantCare",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Tu asistente de jardinería",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(32.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                MainMenuButton(
                    icon = Icons.Default.Search,
                    title = "Buscar Plantas",
                    description = "Encuentra e identifica nuevas plantas",
                    onClick = onNavigateToPlantSearch
                )
            }

            item {
                MainMenuButton(
                    icon = Icons.Default.Home,
                    title = "Mi Jardín",
                    description = "Gestiona tus plantas y espacios",
                    onClick = onNavigateToGarden
                )
            }

            item {
                MainMenuButton(
                    icon = Icons.Default.Schedule,
                    title = "Tareas y Cuidados",
                    description = "Revisa las tareas de cuidado para hoy",
                    onClick = onNavigateToTasks
                )
            }

            item {
                MainMenuButton(
                    icon = Icons.Default.People,
                    title = "Comunidad",
                    description = "Comparte tu progreso y mira el de otros",
                    onClick = onNavigateToCommunity
                )
            }

            item {
                MainMenuButton(
                    icon = Icons.Default.EmojiEvents,
                    title = "Clasificación",
                    description = "Consulta a los mejores cuidadores",
                    onClick = onNavigateToLeaderboard
                )
            }
        }
    }
}

@Composable
fun MainMenuButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    description: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                icon,
                contentDescription = title,
                modifier = Modifier.size(32.dp),
                tint = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
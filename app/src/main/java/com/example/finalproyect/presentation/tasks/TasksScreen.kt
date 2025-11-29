package com.example.finalproyect.presentation.tasks

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.finalproyect.domain.entities.TaskWithPlantDetails
import com.example.finalproyect.ui.theme.TaskFertilize
import com.example.finalproyect.ui.theme.TaskPrune
import com.example.finalproyect.ui.theme.TaskWater
import com.kizitonwose.calendar.compose.HorizontalCalendar
import com.kizitonwose.calendar.compose.rememberCalendarState
import com.kizitonwose.calendar.core.CalendarDay
import com.kizitonwose.calendar.core.firstDayOfWeekFromLocale
import java.text.SimpleDateFormat
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.TextStyle
import java.util.*

@RequiresApi(Build.VERSION_CODES.UPSIDE_DOWN_CAKE)
@Composable
fun TasksScreen(
    userId: String,
    onNavigateToCreatePost: () -> Unit,
    viewModel: TasksViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(userId) {
        viewModel.loadTasks(userId)
    }

    if (uiState.showCreatePostPopup) {
        AlertDialog(
            onDismissRequest = { viewModel.dismissCreatePostPopup() },
            title = { Text("¡Buen trabajo!") },
            text = { Text("Has completado todas tus tareas de hoy. ¿Quieres compartir tu progreso con la comunidad?") },
            confirmButton = {
                Button(onClick = {
                    viewModel.dismissCreatePostPopup()
                    onNavigateToCreatePost()
                }) {
                    Text("Crear Publicación")
                }
            },
            dismissButton = {
                TextButton(onClick = { viewModel.dismissCreatePostPopup() }) {
                    Text("Ahora no")
                }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 16.dp)
    ) {
        Text(
            text = "Tareas y Cuidados",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        Spacer(Modifier.height(16.dp))

        if (uiState.isLoading) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else if (uiState.error != null) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Error: ${uiState.error}", color = MaterialTheme.colorScheme.error)
            }
        } else {
            TasksCalendar(tasksByDate = uiState.tasksForCalendar)
            Spacer(Modifier.height(16.dp))
            HorizontalDivider(
                thickness = 1.dp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.12f)
            )
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Text("Tareas de Hoy", style = MaterialTheme.typography.titleLarge)
                }
                if (uiState.todaysTasks.isEmpty()) {
                    item { Text("¡Todo listo por hoy! No tienes tareas pendientes.", style = MaterialTheme.typography.bodyMedium) }
                } else {
                    items(uiState.todaysTasks) { task ->
                        TaskItem(
                            taskDetails = task,
                            onCompleteTask = { viewModel.completeTask(task.task.id, userId) }
                        )
                    }
                }

                item {
                    Spacer(Modifier.height(16.dp))
                    Text("Próximas Tareas", style = MaterialTheme.typography.titleLarge)
                }
                if (uiState.upcomingTasks.isEmpty()) {
                    item { Text("No hay tareas programadas para esta semana.", style = MaterialTheme.typography.bodyMedium) }
                } else {
                    items(uiState.upcomingTasks) { task ->
                        TaskItem(taskDetails = task, onCompleteTask = { /* No se pueden completar futuras */ }, isFuture = true)
                    }
                }
            }
        }
    }
}

@Composable
fun TasksCalendar(tasksByDate: Map<LocalDate, List<TaskWithPlantDetails>>) {
    val currentMonth = remember { YearMonth.now() }
    val startMonth = remember { currentMonth.minusMonths(1) }
    val endMonth = remember { currentMonth.plusMonths(1) }
    val firstDayOfWeek = remember { firstDayOfWeekFromLocale() }

    val state = rememberCalendarState(
        startMonth = startMonth,
        endMonth = endMonth,
        firstVisibleMonth = currentMonth,
        firstDayOfWeek = firstDayOfWeek
    )

    Column {
        Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)) {
            val daysOfWeek = DayOfWeek.values()
            val sortedDays = daysOfWeek.drop(firstDayOfWeek.value - 1) + daysOfWeek.take(firstDayOfWeek.value - 1)
            for (dayOfWeek in sortedDays) {
                Text(
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center,
                    text = dayOfWeek.getDisplayName(TextStyle.SHORT, Locale.getDefault()),
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        HorizontalCalendar(
            state = state,
            dayContent = { day ->
                Day(day, tasks = tasksByDate[day.date] ?: emptyList())
            },
            monthHeader = { /* Se puede añadir un header del mes si se desea */ }
        )
    }
}


@Composable
fun Day(day: CalendarDay, tasks: List<TaskWithPlantDetails>) {
    Box(
        modifier = Modifier
            .aspectRatio(1f),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = day.date.dayOfMonth.toString(),
                color = if (day.date == LocalDate.now()) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
                fontWeight = if (day.date == LocalDate.now()) FontWeight.Bold else FontWeight.Normal,
                fontSize = 14.sp
            )
            Row {
                tasks.distinctBy { it.task.type }.take(3).forEach { task ->
                    Box(
                        modifier = Modifier
                            .size(6.dp)
                            .clip(CircleShape)
                            .background(getTaskColor(task.task.type))
                    )
                }
            }
        }
    }
}

@Composable
fun TaskItem(
    taskDetails: TaskWithPlantDetails,
    onCompleteTask: () -> Unit,
    isFuture: Boolean = false
) {
    val task = taskDetails.task
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                Box(
                    modifier = Modifier
                        .size(12.dp)
                        .clip(CircleShape)
                        .background(getTaskColor(task.type))
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = task.type,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = taskDetails.plantName,
                        style = MaterialTheme.typography.bodyMedium,
                    )
                    Text(
                        text = "Fecha: ${SimpleDateFormat("dd MMM", Locale.getDefault()).format(Date(task.scheduledDate))}",
                        style = MaterialTheme.typography.labelSmall
                    )
                }
            }

            if (!task.completed && !isFuture) {
                Button(onClick = onCompleteTask) {
                    Text("Completar")
                }
            } else if (task.completed) {
                Text(
                    "Completada",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

fun getTaskColor(type: String): Color {
    return when (type) {
        "Riego" -> TaskWater
        "Fertilización" -> TaskFertilize
        "Poda" -> TaskPrune
        else -> Color.Gray
    }
}
// finalproyect/presentation/tasks/TasksViewModel.kt

package com.example.finalproyect.presentation.tasks

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.finalproyect.domain.entities.TaskWithPlantDetails
import com.example.finalproyect.domain.repository.TaskRepository
import com.example.finalproyect.domain.usecase.task.CompleteTaskUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.ZoneId
import javax.inject.Inject
import com.example.finalproyect.domain.repository.CommunityRepository

data class TasksUiState(
    val isLoading: Boolean = true,
    val error: String? = null,
    val tasksForCalendar: Map<LocalDate, List<TaskWithPlantDetails>> = emptyMap(),
    val todaysTasks: List<TaskWithPlantDetails> = emptyList(),
    val upcomingTasks: List<TaskWithPlantDetails> = emptyList(),
    val showCreatePostPopup: Boolean = false
)

@HiltViewModel
class TasksViewModel @Inject constructor(
    private val taskRepository: TaskRepository,
    private val completeTaskUseCase: CompleteTaskUseCase,
    private val communityRepository: CommunityRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(TasksUiState())
    val uiState: StateFlow<TasksUiState> = _uiState.asStateFlow()

    @RequiresApi(Build.VERSION_CODES.O)
    fun loadTasks(userId: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            // Lógica de fechas robusta con java.time
            val today = LocalDate.now()
            val startOfQuery = today.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli()
            val endOfQuery = today.plusDays(60).atTime(23, 59, 59).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()

            try {
                taskRepository.getTasksWithDetailsByDateRange(
                    userId = userId,
                    startTime = startOfQuery,
                    endTime = endOfQuery
                ).collect { allFetchedTasks ->

                    // 1. Filtrar para "Hoy" y "Próximas"
                    val todaysTasksList = allFetchedTasks.filter {
                        val taskDate = LocalDate.ofInstant(java.time.Instant.ofEpochMilli(it.task.scheduledDate), ZoneId.systemDefault())
                        taskDate.isEqual(today)
                    }

                    val upcomingTasksList = allFetchedTasks.filter {
                        val taskDate = LocalDate.ofInstant(java.time.Instant.ofEpochMilli(it.task.scheduledDate), ZoneId.systemDefault())
                        taskDate.isAfter(today)
                    }

                    // 2. Agrupar todas las tareas por fecha para el calendario
                    val tasksByDateForCalendar = allFetchedTasks.groupBy {
                        LocalDate.ofInstant(
                            java.time.Instant.ofEpochMilli(it.task.scheduledDate),
                            ZoneId.systemDefault()
                        )
                    }

                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            tasksForCalendar = tasksByDateForCalendar,
                            todaysTasks = todaysTasksList,
                            upcomingTasks = upcomingTasksList
                        )
                    }
                }
            } catch (e: Exception) {
                _uiState.update { it.copy(isLoading = false, error = e.message ?: "Unknown error") }
            }
        }
    }

    fun completeTask(taskId: String, userId: String) {
        viewModelScope.launch {
            // Encuentra la tarea que se está completando para obtener sus detalles
            val taskToComplete = _uiState.value.todaysTasks.find { it.task.id == taskId } ?: return@launch

            completeTaskUseCase(taskId)
                .onSuccess {
                    // Otorga los puntos correspondientes
                    val points = taskToComplete.task.pointsAwarded.toLong()
                    val scoreField = when (taskToComplete.task.type) {
                        "Riego" -> "wateringScore"
                        "Fertilización" -> "fertilizingScore"
                        "Poda" -> "pruningScore"
                        else -> "totalPoints" // Fallback, aunque no debería pasar
                    }

                    // No actualizamos totalPoints directamente aquí, la transacción lo hace
                    if (scoreField != "totalPoints") {
                        communityRepository.incrementUserScore(userId, scoreField, points)
                    } else {
                        communityRepository.incrementUserScore(userId, "totalPoints", points)
                    }


                    checkIfDayIsComplete(userId)
                }
                .onFailure { exception ->
                    _uiState.update { it.copy(error = exception.message ?: "Failed to complete task") }
                }
        }
    }

    private suspend fun checkIfDayIsComplete(userId: String) {
        val todayStart = LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli()
        val todayEnd = LocalDate.now().atTime(23, 59, 59).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()

        val incompleteCount = taskRepository.getIncompleteTasksCountForDay(userId, todayStart, todayEnd)
        if (incompleteCount == 0) {
            _uiState.update { it.copy(showCreatePostPopup = true) }
        }
    }

    fun dismissCreatePostPopup() {
        _uiState.update { it.copy(showCreatePostPopup = false) }
    }
}
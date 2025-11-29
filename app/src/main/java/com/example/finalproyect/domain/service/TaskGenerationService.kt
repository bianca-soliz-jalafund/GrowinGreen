// finalproyect/domain/service/TaskGenerationService.kt

package com.example.finalproyect.domain.service

import android.util.Log // <<< 1. IMPORTA LA LIBRERÍA DE LOG
import com.example.finalproyect.domain.entities.Plant
import com.example.finalproyect.domain.entities.Task
import java.util.Calendar
import java.util.UUID
import javax.inject.Inject

class TaskGenerationService @Inject constructor(
    private val careGuideService: PlantCareGuideService
) {

    fun generateRecurringTasksForPlant(plant: Plant, userId: String): List<Task> {
        val params = careGuideService.getCareParameters(plant)
        // <<< 2. AÑADE ESTA LÍNEA DE LOG PARA VER QUÉ PARÁMETROS SE CARGAN >>>
        Log.d("TaskGeneration", "Params for '${plant.scientificName}': watering=${params.wateringFrequency}, fertilizing=${params.fertilizingFrequency}, pruning=${params.pruningFrequency}")

        val tasks = mutableListOf<Task>()
        val today = Calendar.getInstance()
        val endDate = Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, 60) }

        val generate = { frequency: Int, type: String, points: Int ->
            if (frequency > 0) {
                val taskCalendar = today.clone() as Calendar
                while (taskCalendar.before(endDate)) {
                    tasks.add(
                        Task(
                            id = UUID.randomUUID().toString(),
                            plantId = plant.id,
                            userId = userId,
                            type = type,
                            scheduledDate = taskCalendar.timeInMillis,
                            completed = false,
                            pointsAwarded = points
                        )
                    )
                    taskCalendar.add(Calendar.DAY_OF_YEAR, frequency)
                }
            }
        }

        generate(params.wateringFrequency, "Riego", params.wateringPoints)
        generate(params.fertilizingFrequency, "Fertilización", params.fertilizingPoints)
        generate(params.pruningFrequency, "Poda", params.pruningPoints)

        // <<< 3. AÑADE ESTA LÍNEA DE LOG PARA VER CUÁNTAS TAREAS SE CREARON >>>
        Log.d("TaskGeneration", "Generated ${tasks.size} tasks for plant ${plant.customName ?: plant.commonName}")

        return tasks
    }
}
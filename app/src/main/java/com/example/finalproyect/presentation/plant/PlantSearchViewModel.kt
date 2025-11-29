// finalproyect/presentation/plant/PlantSearchViewModel.kt

package com.example.finalproyect.presentation.plant

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.finalproyect.data.remote.dto.PlantNetResultDto
import com.example.finalproyect.domain.entities.Plant
import com.example.finalproyect.domain.repository.PlantRepository
import com.example.finalproyect.domain.usecase.plant.AddPlantToGardenUseCase
import com.example.finalproyect.domain.usecase.plant.GetUserPlantsUseCase
import com.example.finalproyect.domain.usecase.plant.SearchPlantsUseCase
import com.example.finalproyect.domain.usecase.task.GenerateTasksForPlantUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PlantSearchViewModel @Inject constructor(
    private val searchPlantsUseCase: SearchPlantsUseCase,
    private val plantRepository: PlantRepository,
    private val addPlantToGardenUseCase: AddPlantToGardenUseCase,
    private val getUserPlantsUseCase: GetUserPlantsUseCase,
    private val generateTasksForPlantUseCase: GenerateTasksForPlantUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(PlantSearchUiState())
    val uiState: StateFlow<PlantSearchUiState> = _uiState.asStateFlow()

    private val _searchResults = MutableStateFlow<List<Plant>>(emptyList())
    val searchResults: StateFlow<List<Plant>> = _searchResults.asStateFlow()

    private val _identificationResults = MutableStateFlow<List<PlantNetResultDto>>(emptyList())
    val identificationResults: StateFlow<List<PlantNetResultDto>> = _identificationResults.asStateFlow()

    fun searchPlants(query: String) {
        if (query.isBlank()) return

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            _identificationResults.value = emptyList() // <<< CAMBIO: Limpiamos la otra lista

            searchPlantsUseCase(query)
                .onSuccess { plants ->
                    _searchResults.value = plants
                    _uiState.update { it.copy(isLoading = false) }
                }
                .onFailure { exception ->
                    _uiState.update { it.copy(isLoading = false, error = exception.message) }
                }
        }
    }

    // <<< NUEVA FUNCIÓN: Wrapper para la búsqueda que actualiza el estado de carga >>>
    fun fetchPlantDetailsByName(name: String) {
        searchPlants(name)
    }

    fun identifyPlantFromUri(imageUri: Uri) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            _searchResults.value = emptyList() // <<< CAMBIO: Limpiamos la otra lista

            plantRepository.identifyPlantFromUri(imageUri)
                .onSuccess { results ->
                    _identificationResults.value = results
                    _uiState.update { it.copy(isLoading = false) }
                }
                .onFailure { exception ->
                    _uiState.update { it.copy(isLoading = false, error = exception.message) }
                }
        }
    }

    fun addPlantToGarden(plant: Plant, userId: String, customName: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }

            addPlantToGardenUseCase(plant, userId, customName)
                .onSuccess { plantAdded ->
                    generateTasksForPlantUseCase(plantAdded, userId)
                        .onSuccess {
                            _uiState.update { it.copy(isLoading = false, message = "${plantAdded.customName} added! Smart tasks generated.") }
                        }
                        .onFailure {
                            _uiState.update { it.copy(isLoading = false, message = "${plantAdded.commonName} added, but tasks failed to generate.") }
                        }
                }
                .onFailure { exception ->
                    _uiState.update { it.copy(isLoading = false, error = exception.message) }
                }
        }
    }

    fun clearError() {
        _uiState.update { it.copy(error = null) }
    }

    fun clearMessage() {
        _uiState.update { it.copy(message = null) }
    }
}

data class PlantSearchUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val message: String? = null
)
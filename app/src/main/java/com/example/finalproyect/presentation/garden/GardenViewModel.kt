package com.example.finalproyect.presentation.garden

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.finalproyect.domain.entities.Plant
import com.example.finalproyect.domain.entities.Place
import com.example.finalproyect.domain.usecase.garden.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GardenViewModel @Inject constructor(
    private val getUserGardenUseCase: GetUserGardenUseCase,
    private val getUserPlacesUseCase: GetUserPlacesUseCase,
    private val createPlaceUseCase: CreatePlaceUseCase,
    private val updatePlantUseCase: UpdatePlantUseCase,
    private val deletePlantUseCase: DeletePlantUseCase
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(GardenUiState())
    val uiState: StateFlow<GardenUiState> = _uiState.asStateFlow()
    
    private val _userPlants = MutableStateFlow<List<Plant>>(emptyList())
    val userPlants: StateFlow<List<Plant>> = _userPlants.asStateFlow()
    
    private val _userPlaces = MutableStateFlow<List<Place>>(emptyList())
    val userPlaces: StateFlow<List<Place>> = _userPlaces.asStateFlow()
    
    fun loadUserGarden(userId: String) {
        viewModelScope.launch {
            getUserGardenUseCase(userId).collect { plants ->
                _userPlants.value = plants
            }
        }
    }
    
    fun loadUserPlaces(userId: String) {
        viewModelScope.launch {
            getUserPlacesUseCase(userId).collect { places ->
                _userPlaces.value = places
            }
        }
    }
    
    fun createPlace(
        name: String,
        latitude: Double,
        longitude: Double,
        description: String?,
        userId: String
    ) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            createPlaceUseCase(name, latitude, longitude, description, userId)
                .onSuccess {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        message = "Place created successfully!"
                    )
                    loadUserPlaces(userId)
                }
                .onFailure { exception ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = exception.message
                    )
                }
        }
    }
    
    fun updatePlant(plant: Plant) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            updatePlantUseCase(plant)
                .onSuccess {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        message = "Plant updated successfully!"
                    )
                }
                .onFailure { exception ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = exception.message
                    )
                }
        }
    }
    
    fun deletePlant(plant: Plant) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            deletePlantUseCase(plant)
                .onSuccess {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        message = "Plant deleted successfully!"
                    )
                }
                .onFailure { exception ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = exception.message
                    )
                }
        }
    }
    
    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
    
    fun clearMessage() {
        _uiState.value = _uiState.value.copy(message = null)
    }
}

data class GardenUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val message: String? = null
)


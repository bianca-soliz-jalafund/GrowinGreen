package com.example.finalproyect.presentation.community

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.finalproyect.domain.usecase.community.CreatePostUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CreatePostUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val postCreatedSuccessfully: Boolean = false
)

@HiltViewModel
class CreatePostViewModel @Inject constructor(
    private val createPostUseCase: CreatePostUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(CreatePostUiState())
    val uiState: StateFlow<CreatePostUiState> = _uiState.asStateFlow()

    fun createPost(
        userId: String,
        username: String,
        userProfileImageUrl: String?,
        content: String
    ) {
        if (content.isBlank()) {
            _uiState.update { it.copy(error = "El contenido no puede estar vacío.") }
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            createPostUseCase(
                userId = userId,
                username = username,
                userProfileImageUrl = userProfileImageUrl,
                content = content,
                imageUrl = null // Se puede añadir lógica para subir imagen
            ).onSuccess {
                _uiState.update { it.copy(isLoading = false, postCreatedSuccessfully = true) }
            }.onFailure { exception ->
                _uiState.update { it.copy(isLoading = false, error = exception.message) }
            }
        }
    }
}
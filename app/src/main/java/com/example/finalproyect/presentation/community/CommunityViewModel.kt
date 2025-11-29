package com.example.finalproyect.presentation.community

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.finalproyect.domain.entities.Post
import com.example.finalproyect.domain.entities.User
import com.example.finalproyect.domain.repository.CommunityRepository
import com.example.finalproyect.domain.usecase.community.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CommunityViewModel @Inject constructor(
    private val createPostUseCase: CreatePostUseCase,
    private val getAllPostsUseCase: GetAllPostsUseCase,
    private val likePostUseCase: LikePostUseCase,
    private val unlikePostUseCase: UnlikePostUseCase,
    private val getLeaderboardUseCase: GetLeaderboardUseCase,
    private val uploadPostImageUseCase: UploadPostImageUseCase,
    private val communityRepository: CommunityRepository
) : ViewModel() {

    companion object {
        private const val POINTS_PER_LIKE = 5L
    }

    private val _uiState = MutableStateFlow(CommunityUiState())
    val uiState: StateFlow<CommunityUiState> = _uiState.asStateFlow()
    
    private val _posts = MutableStateFlow<List<Post>>(emptyList())
    val posts: StateFlow<List<Post>> = _posts.asStateFlow()
    
    private val _leaderboard = MutableStateFlow<List<User>>(emptyList())
    val leaderboard: StateFlow<List<User>> = _leaderboard.asStateFlow()

    init {
        loadPosts()
        refreshCommunityFeed()
    }
    fun loadPosts() {
        viewModelScope.launch {
            getAllPostsUseCase().collect { posts ->
                _posts.value = posts
            }
        }
    }

    fun refreshCommunityFeed() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            communityRepository.refreshPosts()
                .onSuccess {
                    _uiState.update { it.copy(isLoading = false) }
                }
                .onFailure { exception ->
                    _uiState.update { it.copy(isLoading = false, error = "Failed to refresh feed: ${exception.message}") }
                }
        }
    }

    private val _selectedFilter = MutableStateFlow(LeaderboardFilter.GENERAL)
    val selectedFilter: StateFlow<LeaderboardFilter> = _selectedFilter.asStateFlow()

    fun selectFilter(filter: LeaderboardFilter) {
        _selectedFilter.value = filter
        loadLeaderboard() // Recarga el leaderboard con el nuevo filtro
    }

    fun loadLeaderboard() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            val filterField = _selectedFilter.value.field

            getLeaderboardUseCase(filterField)
                .onSuccess { users ->
                    _leaderboard.value = users
                    _uiState.value = _uiState.value.copy(isLoading = false)
                }
                .onFailure { exception ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = exception.message
                    )
                }
        }
    }
    
    fun createPost(
        userId: String,
        username: String,
        userProfileImageUrl: String?,
        content: String,
        imageUri: String?
    ) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            val imageUrl = if (imageUri != null) {
                uploadPostImageUseCase(imageUri).getOrNull()
            } else null
            
            createPostUseCase(userId, username, userProfileImageUrl, content, imageUrl)
                .onSuccess {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        message = "Post created successfully!"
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

    fun likePost(postId: String, currentUserId: String) { // Renombrado para claridad
        viewModelScope.launch {
            val post = _posts.value.find { it.id == postId } ?: return@launch
            val authorId = post.userId

            // El usuario no puede ganar puntos por dar like a su propio post
            if (authorId == currentUserId) return@launch

            likePostUseCase(postId, currentUserId)
                .onSuccess {
                    // Otorgar puntos al autor del post
                    communityRepository.incrementUserScore(authorId, "socialScore", POINTS_PER_LIKE)
                }
                .onFailure { exception ->
                    _uiState.value = _uiState.value.copy(error = exception.message)
                }
        }
    }
    
    fun unlikePost(postId: String, userId: String) {
        viewModelScope.launch {
            unlikePostUseCase(postId, userId)
                .onFailure { exception ->
                    _uiState.value = _uiState.value.copy(error = exception.message)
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

data class CommunityUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val message: String? = null
)


// finalproyect/presentation/navigation/PlantCareNavigation.kt

package com.example.finalproyect.presentation.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.finalproyect.presentation.auth.AuthScreen
import com.example.finalproyect.presentation.auth.AuthViewModel
import com.example.finalproyect.presentation.community.CommunityScreen
import com.example.finalproyect.presentation.community.CreatePostScreen
import com.example.finalproyect.presentation.community.LeaderboardScreen
import com.example.finalproyect.presentation.garden.GardenScreen
import com.example.finalproyect.presentation.plant.PlantSearchScreen
import com.example.finalproyect.presentation.tasks.TasksScreen

@RequiresApi(Build.VERSION_CODES.UPSIDE_DOWN_CAKE)
@Composable
fun PlantCareNavigation(navController: NavHostController) {
    val authViewModel: AuthViewModel = hiltViewModel()
    val currentUser by authViewModel.currentUser.collectAsStateWithLifecycle()

    NavHost(
        navController = navController,

        startDestination = if (currentUser != null) "main" else "auth"
    ) {
        composable("auth") {
            AuthScreen(
                onNavigateToMain = {
                    navController.navigate("main") {
                        popUpTo("auth") { inclusive = true }
                    }
                }
            )
        }

        composable("main") {
            MainScreen(
                onNavigateToPlantSearch = { navController.navigate("plant_search") },
                onNavigateToGarden = { navController.navigate("garden") },
                onNavigateToTasks = { navController.navigate("tasks") },
                onNavigateToCommunity = { navController.navigate("community") },
                onNavigateToLeaderboard = { navController.navigate("leaderboard") }
            )
        }

        composable("plant_search") {
            currentUser?.let { user ->
                PlantSearchScreen(
                    userId = user.uid,
                    onNavigateToPlantDetail = { /* Navegar a detalles */ }
                )
            }
        }

        composable("garden") {
            currentUser?.let { user ->
                GardenScreen(
                    userId = user.uid,
                    onNavigateToPlantDetail = { /* Navegar a detalles */ },
                    onNavigateToCreatePlace = { /* Navegar a crear lugar */ }
                )
            }
        }

        composable("tasks") {
            currentUser?.let { user ->
                TasksScreen(
                    userId = user.uid,
                    onNavigateToCreatePost = {
                        navController.navigate("create_post")
                    }
                )
            }
        }

        composable("community") {
            currentUser?.let { user ->
                CommunityScreen(
                    currentUserId = user.uid
                )
            }
        }

        composable("leaderboard") {
            LeaderboardScreen()
        }

        composable("create_post") {
            currentUser?.let { user ->
                CreatePostScreen(
                    userId = user.uid,
                    username = user.username,
                    userProfileImageUrl = user.profileImageUrl,
                    onPostCreated = {
                        navController.navigate("community") {
                            popUpTo("create_post") { inclusive = true }
                        }
                    }
                )
            }
        }
    }
}
package com.example.finalproyect.presentation.plant

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.finalproyect.R
import com.example.finalproyect.data.remote.dto.PlantNetResultDto
import com.example.finalproyect.domain.entities.Plant
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.Objects

val plantCategories = listOf("Rosa", "Cactus", "Helecho", "Orquídea", "Girasol")

fun Context.createImageUri(): Uri {
    val timeStamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
    val imageFileName = "JPEG_${timeStamp}_"
    val image = File.createTempFile(
        imageFileName,
        ".jpg",
        externalCacheDir
    )
    return FileProvider.getUriForFile(
        this,
        "${this.packageName}.provider",
        Objects.requireNonNull(image)
    )
}

@Composable
fun PlantSearchScreen(
    userId: String,
    onNavigateToPlantDetail: (Plant) -> Unit,
    viewModel: PlantSearchViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val searchResults by viewModel.searchResults.collectAsStateWithLifecycle()
    val identificationResults by viewModel.identificationResults.collectAsStateWithLifecycle()
    val context = LocalContext.current

    var searchQuery by remember { mutableStateOf("") }
    var showAddDialog by remember { mutableStateOf<Plant?>(null) }
    var customPlantName by remember { mutableStateOf("") }
    var cameraImageUri by remember { mutableStateOf<Uri?>(null) }

    val galleryPermission = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        Manifest.permission.READ_MEDIA_IMAGES
    } else {
        Manifest.permission.READ_EXTERNAL_STORAGE
    }

    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let { viewModel.identifyPlantFromUri(it) }
    }

    val galleryPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        if (isGranted) {
            galleryLauncher.launch("image/*")
        } else {
            Toast.makeText(context, "El permiso de galería es necesario para seleccionar fotos.", Toast.LENGTH_SHORT).show()
        }
    }

    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success: Boolean ->
        if (success) {
            cameraImageUri?.let { viewModel.identifyPlantFromUri(it) }
        }
    }

    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        if (isGranted) {
            cameraImageUri = context.createImageUri()
            cameraLauncher.launch(cameraImageUri)
        } else {
            Toast.makeText(context, "El permiso de cámara es necesario para tomar fotos.", Toast.LENGTH_SHORT).show()
        }
    }

    LaunchedEffect(uiState.message) {
        uiState.message?.let {
            Toast.makeText(context, it, Toast.LENGTH_LONG).show()
            viewModel.clearMessage()
        }
    }

    LaunchedEffect(showAddDialog) {
        showAddDialog?.let {
            customPlantName = it.commonName
        }
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Busca y Descubre", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            label = { Text("Buscar por nombre...") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            trailingIcon = {
                Row {
                    IconButton(onClick = {
                        val permissionStatus = ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA)
                        if (permissionStatus == PackageManager.PERMISSION_GRANTED) {
                            cameraImageUri = context.createImageUri()
                            cameraLauncher.launch(cameraImageUri)
                        } else {
                            cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                        }
                    }) {
                        Icon(Icons.Default.CameraAlt, "Identificar con Cámara")
                    }

                    IconButton(onClick = {
                        val permissionStatus = ContextCompat.checkSelfPermission(context, galleryPermission)
                        if (permissionStatus == PackageManager.PERMISSION_GRANTED) {
                            galleryLauncher.launch("image/*")
                        } else {
                            galleryPermissionLauncher.launch(galleryPermission)
                        }
                    }) {
                        Icon(Icons.Default.PhotoLibrary, "Identificar desde Galería")
                    }
                }
            }
        )

        Button(
            onClick = { if (searchQuery.isNotBlank()) viewModel.searchPlants(searchQuery) },
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
        ) { Text("Buscar") }

        Spacer(Modifier.height(16.dp))

        Text("Explora Categorías", style = MaterialTheme.typography.titleMedium)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp), contentPadding = PaddingValues(vertical = 8.dp)) {
            items(plantCategories) { category ->
                SuggestionChip(onClick = {
                    searchQuery = category
                    viewModel.searchPlants(category)
                }, label = { Text(category) })
            }
        }
        Spacer(Modifier.height(16.dp))

        if (uiState.isLoading) {
            Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
        }

        uiState.error?.let { error ->
            Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)) {
                Text(text = error, modifier = Modifier.padding(16.dp), color = MaterialTheme.colorScheme.onErrorContainer)
            }
        }

        if (identificationResults.isNotEmpty()) {
            Text("Resultados de Identificación", style = MaterialTheme.typography.titleLarge)
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp), contentPadding = PaddingValues(top = 8.dp)) {
                items(identificationResults) { result ->
                    IdentificationResultCard(
                        result = result,
                        onSelect = {
                            viewModel.fetchPlantDetailsByName(result.species.scientificName)
                        }
                    )
                }
            }
        } else {
            Text("Resultados de Búsqueda", style = MaterialTheme.typography.titleLarge)
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp), contentPadding = PaddingValues(top = 8.dp)) {
                items(searchResults) { plant ->
                    PlantCard(
                        plant = plant,
                        onPlantClick = { onNavigateToPlantDetail(plant) },
                        onAddToGarden = { showAddDialog = plant }
                    )
                }
            }
        }

        showAddDialog?.let { plant ->
            AddPlantDialog(
                customName = customPlantName,
                onNameChange = { customPlantName = it },
                onConfirm = {
                    viewModel.addPlantToGarden(plant, userId, customPlantName)
                    showAddDialog = null
                },
                onDismiss = {
                    showAddDialog = null
                }
            )
        }
    }
}

@Composable
fun PlantCard(plant: Plant, onPlantClick: () -> Unit, onAddToGarden: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            AsyncImage(
                model = plant.imageUrl,
                contentDescription = plant.commonName,
                placeholder = painterResource(id = R.drawable.ic_plant_placeholder),
                error = painterResource(id = R.drawable.ic_plant_placeholder),
                modifier = Modifier.size(80.dp).clip(MaterialTheme.shapes.small),
                contentScale = ContentScale.Crop
            )
            Spacer(Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(plant.commonName, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(plant.scientificName, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(Modifier.height(8.dp))
                Button(onClick = onAddToGarden, modifier = Modifier.fillMaxWidth()) {
                    Text("Añadir a mi jardín")
                }
            }
        }
    }
}

@Composable
fun IdentificationResultCard(result: PlantNetResultDto, onSelect: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onSelect)
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = result.species.commonNames.firstOrNull() ?: result.species.scientificName,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = result.species.scientificName,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(Modifier.width(16.dp))
            Text(
                text = "${"%.1f".format(result.score * 100)}%",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
fun AddPlantDialog(
    customName: String,
    onNameChange: (String) -> Unit,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Añadir a Tu Jardín") },
        text = {
            Column {
                Text("Dale un nombre a tu nueva planta para identificarla fácilmente.")
                Spacer(Modifier.height(16.dp))
                OutlinedTextField(
                    value = customName,
                    onValueChange = onNameChange,
                    label = { Text("Apodo de la planta") },
                    singleLine = true
                )
            }
        },
        confirmButton = {
            Button(onClick = onConfirm, enabled = customName.isNotBlank()) { Text("Añadir") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancelar") }
        }
    )
}
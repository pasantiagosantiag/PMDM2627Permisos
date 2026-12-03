package com.example.pmdm2627permisos.ui.viewmodels


import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.result.launch
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddAPhoto
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.pmdm2627permisos.ui.components.FotoItem


@Composable
fun GaleriaScreen(
    viewModel: GaleriaViewModel,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val fotos by viewModel.fotos.collectAsState()

    // es una activdad propia de Android, abre una nueva aplicacion/actividad
    val cameraLauncher = rememberLauncherForActivityResult(
        //que abra algo que permita hacer fotos, lo que tenga configurado
        contract = ActivityResultContracts.TakePicturePreview()
    ) {
        //cuando se tome la foto, se devuelve un mapa de bits con el resultado
        //de la actividad
            bitmap ->
        if (bitmap != null) {
            viewModel.save(bitmap)
        }
    }

    // Launcher para solicitar el permiso de cámara
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            //se puede abrir la camara
            cameraLauncher.launch()
        }
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    val hasPermission = ContextCompat.checkSelfPermission(
                        context,
                        Manifest.permission.CAMERA
                    ) == PackageManager.PERMISSION_GRANTED
                    //si se tiene permiso se arranca
                    if (hasPermission) {
                        cameraLauncher.launch()
                    } else {
                        //se pide permiso en el laucher anterior
                        permissionLauncher.launch(Manifest.permission.CAMERA)
                    }
                }
            ) {
                Icon(
                    imageVector = Icons.Default.AddAPhoto,
                    contentDescription = "Hacer foto"
                )
            }
        }
    ) { paddingValues ->
        if (fotos.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No hay fotos guardadas. Pulsa el botón para hacer una.",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(
                    top = paddingValues.calculateTopPadding() + 8.dp,
                    bottom = paddingValues.calculateBottomPadding() + 80.dp,
                    start = 8.dp,
                    end = 8.dp
                ),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(fotos, key = { it.absolutePath }) { file ->
                    FotoItem(
                        file = file,
                        onDeleteClick = { viewModel.remove(file) }
                    )
                }
            }
        }
    }
}

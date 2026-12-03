package com.example.pmdm2627permisos.ui.viewmodels

import android.graphics.Bitmap
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pmdm2627permisos.application.AddImagesUseCase
import com.example.pmdm2627permisos.application.GetAllImagesUseCase
import com.example.pmdm2627permisos.application.RemoveImagesUseCase
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.io.File

class GaleriaViewModel(
    private val getAllImagesUseCase: GetAllImagesUseCase,
    private val addImagesUseCase: AddImagesUseCase,
    private val removeImagesUseCase: RemoveImagesUseCase
): ViewModel() {
    val fotos: StateFlow<List<File>> = getAllImagesUseCase.invoke()
    fun save(bitmap: Bitmap) {
        viewModelScope.launch {
            addImagesUseCase.invoke(bitmap)
        }
    }
    fun remove(file:File){
        viewModelScope.launch {
            removeImagesUseCase.invoke(file)
        }
    }
}
package com.example.pmdm2627permisos.domain

import android.content.Context
import android.graphics.Bitmap
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.withContext
import java.io.File


interface ImagesRepository {

    val fotos: StateFlow<List<File>>

    suspend fun guardarBitmapEnInterno(bitmap: Bitmap) ;

    suspend fun eliminarFoto(archivo: File)

}
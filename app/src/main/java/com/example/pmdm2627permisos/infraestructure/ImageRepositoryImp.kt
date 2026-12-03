package com.example.pmdm2627permisos.infraestructure

import android.content.Context
import android.graphics.Bitmap
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream
import com.example.pmdm2627permisos.domain.ImagesRepository

class ImagesRepositoryImp(context: Context):  ImagesRepository {

    private val appContext = context.applicationContext

    private val _fotos = MutableStateFlow(leerFotosDesdeDisco())
    override val fotos: StateFlow<List<File>> = _fotos.asStateFlow()

    override suspend fun guardarBitmapEnInterno(bitmap: Bitmap) = withContext(Dispatchers.IO) {
        val archivo = File(appContext.filesDir, "foto_${System.currentTimeMillis()}.jpg")
        FileOutputStream(archivo).use { out ->
            bitmap.compress(Bitmap.CompressFormat.JPEG, 90, out)
        }

        _fotos.value = leerFotosDesdeDisco()
    }

    override suspend fun eliminarFoto(archivo: File) = withContext(Dispatchers.IO) {
        if (archivo.exists() && archivo.delete()) {
            _fotos.value = leerFotosDesdeDisco()
        }
    }
    private fun leerFotosDesdeDisco(): List<File> {
        return appContext.filesDir.listFiles()
            ?.filter { it.name.endsWith(".jpg") }
            ?.sortedByDescending { it.lastModified() }
            ?: emptyList()
    }
}
package com.example.pmdm2627permisos.application


import android.graphics.Bitmap
import com.example.pmdm2627permisos.domain.Character
import com.example.pmdm2627permisos.domain.ImagesRepository
import com.example.pmdm2627permisos.domain.RickyRepository
import kotlinx.coroutines.flow.Flow
import okio.FileHandle
import java.io.File


class AddImagesUseCase (private val repository: ImagesRepository) {
      suspend fun invoke(bitMap: Bitmap) {
        return repository.guardarBitmapEnInterno(bitMap)
    }
}
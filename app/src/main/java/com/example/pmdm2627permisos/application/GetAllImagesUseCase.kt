package com.example.pmdm2627permisos.application


import com.example.pmdm2627permisos.domain.Character
import com.example.pmdm2627permisos.domain.ImagesRepository
import com.example.pmdm2627permisos.domain.RickyRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import okio.FileHandle
import java.io.File


class GetAllImagesUseCase (private val repository: ImagesRepository) {
      fun invoke(): StateFlow<List<File>> {
        return repository.fotos
    }
}
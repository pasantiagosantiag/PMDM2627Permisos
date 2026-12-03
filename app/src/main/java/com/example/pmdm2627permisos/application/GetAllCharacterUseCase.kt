package com.example.pmdm2627permisos.application


import com.example.pmdm2627permisos.domain.Character
import com.example.pmdm2627permisos.domain.RickyRepository
import kotlinx.coroutines.flow.Flow



class GetAllCharacterUseCase (private val repository: RickyRepository) {
      fun invoke(): Flow<List<Character>> {
        return repository.getAll()
    }
}
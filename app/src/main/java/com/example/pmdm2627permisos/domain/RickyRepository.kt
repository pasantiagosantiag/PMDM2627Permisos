package com.example.pmdm2627permisos.domain

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

interface RickyRepository {

    fun getAll(): StateFlow<List<Character>>
    fun refresh()

}
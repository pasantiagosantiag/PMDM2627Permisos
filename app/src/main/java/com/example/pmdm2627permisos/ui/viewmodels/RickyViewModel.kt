package com.example.pmdm2627permisos.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pmdm2627permisos.application.GetAllCharacterUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import com.example.pmdm2627permisos.domain.Character

class RickyViewModel(
    private val getAllUseCase: GetAllCharacterUseCase,

    ): ViewModel() {
    private val _items: StateFlow<List<Character>> = getAllUseCase.invoke().stateIn(
        scope = viewModelScope, // Vinculado al ciclo de vida del ViewModel
        started = SharingStarted.WhileSubscribed(5000), // Optimiza la memoria al pausar si la app va a segundo plano
        initialValue = emptyList() // Estado inicial mientras cargan los datos
    )
    private val _searchFilter: MutableStateFlow<String> = MutableStateFlow("")
    val searchFilter: StateFlow<String> = _searchFilter
    val items = combine(_items, _searchFilter) { items, searchFilter ->
        if (searchFilter.isBlank()) {
            items
        } else {
            items.filter {
                it.name.value.contains(searchFilter, ignoreCase = true) }
        }
    }.stateIn(
        scope = viewModelScope, // El scope del ViewModel, gestor de corrutinas,operaciones sencillas
        //se ejecuta en el hilo principal
        started = SharingStarted.WhileSubscribed(5000), // Mantiene activo el flujo 5s tras perder observadores
        initialValue = emptyList() // Valor inicial mientras emite el caso de uso
    )

    fun onSearchQueryChanged(query: String) {
        _searchFilter.value=  query
    }

}
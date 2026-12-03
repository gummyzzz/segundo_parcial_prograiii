package com.example.segundo_parcial_prograiii.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.segundo_parcial_prograiii.data.repository.ProductRepository
import com.example.segundo_parcial_prograiii.data.repository.ProductRepositoryImpl
import com.example.segundo_parcial_prograiii.data.repository.Resultado
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProductViewModel(
    private val repository: ProductRepository = ProductRepositoryImpl(),
) : ViewModel() {

    private val _uiState = MutableStateFlow<ProductUiState>(ProductUiState.Cargando)
    val uiState: StateFlow<ProductUiState> = _uiState.asStateFlow()

    init {
        obtenerProductos()
    }

    fun obtenerProductos() {
        viewModelScope.launch {
            _uiState.value = ProductUiState.Cargando
            when (val resultado = repository.obtenerProductos()) {
                is Resultado.Exito -> {
                    _uiState.value = ProductUiState.Exito(resultado.datos)
                }
                is Resultado.Error -> {
                    _uiState.value = ProductUiState.Error(resultado.mensaje)
                }
            }
        }
    }

    fun cargarProductos() {
        obtenerProductos()
    }

    fun recargar() {
        obtenerProductos()
    }
}

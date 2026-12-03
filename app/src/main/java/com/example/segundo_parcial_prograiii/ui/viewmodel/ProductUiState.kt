package com.example.segundo_parcial_prograiii.ui.viewmodel

import com.example.segundo_parcial_prograiii.model.Product

sealed interface ProductUiState {
    data object Cargando : ProductUiState
    data class Exito(val productos: List<Product>) : ProductUiState
    data class Error(val mensaje: String) : ProductUiState
}

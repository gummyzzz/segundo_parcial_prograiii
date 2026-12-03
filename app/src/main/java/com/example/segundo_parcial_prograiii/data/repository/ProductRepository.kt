package com.example.segundo_parcial_prograiii.data.repository

import com.example.segundo_parcial_prograiii.data.remote.ProductApiService
import com.example.segundo_parcial_prograiii.data.remote.RetrofitClient
import com.example.segundo_parcial_prograiii.model.Product
import com.example.segundo_parcial_prograiii.model.aModelo

interface ProductRepository {
    suspend fun getProducts(): Resultado<List<Product>>
    suspend fun obtenerProductos(): Resultado<List<Product>> = getProducts()
}

class ProductRepositoryImpl(
    private val apiService: ProductApiService = RetrofitClient.productApiService
) : ProductRepository {
    override suspend fun getProducts(): Resultado<List<Product>> {
        return try {
            val response = apiService.getProducts()
            val productos = response.products.map { it.aModelo() }
            Resultado.Exito(productos)
        } catch (e: Exception) {
            Resultado.Error(e.message ?: "Error al obtener los productos")
        }
    }
}

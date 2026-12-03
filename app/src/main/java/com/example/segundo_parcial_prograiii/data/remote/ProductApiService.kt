package com.example.segundo_parcial_prograiii.data.remote

import com.example.segundo_parcial_prograiii.data.remote.dto.ProductListResponse
import retrofit2.http.GET

interface ProductApiService {
    @GET("products")
    suspend fun getProducts(): ProductListResponse
}

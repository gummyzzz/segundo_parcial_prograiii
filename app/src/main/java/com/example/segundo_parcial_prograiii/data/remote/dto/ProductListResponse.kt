package com.example.segundo_parcial_prograiii.data.remote.dto

import com.google.gson.annotations.SerializedName

data class ProductListResponse(
    @SerializedName("products")
    val products: List<ProductDto>
)

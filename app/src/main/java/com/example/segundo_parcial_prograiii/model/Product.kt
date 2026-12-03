package com.example.segundo_parcial_prograiii.model

import com.example.segundo_parcial_prograiii.data.remote.dto.ProductDto

data class Product(
    val id: Int,
    val title: String,
    val price: Double,
    val thumbnail: String
)

fun ProductDto.aModelo(): Product {
    return Product(
        id = id,
        title = title,
        price = price,
        thumbnail = thumbnail
    )
}

package ru.footballstore.data.remote

import retrofit2.http.GET

data class ProductResponse(val products: List<ProductDto> = emptyList())
data class ProductDto(
    val id: Int,
    val title: String,
    val description: String,
    val price: Double,
    val thumbnail: String
)

interface ProductApi {
    @GET("products/category/sports-accessories")
    suspend fun getProducts(): ProductResponse
}

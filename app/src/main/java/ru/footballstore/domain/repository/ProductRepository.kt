package ru.footballstore.domain.repository

import kotlinx.coroutines.flow.Flow
import ru.footballstore.domain.model.Product

interface ProductRepository {
    suspend fun getProducts(): Result<List<Product>>
    fun getSavedProducts(): Flow<List<Product>>
    suspend fun saveProduct(product: Product)
    suspend fun removeProduct(productId: Int)
}

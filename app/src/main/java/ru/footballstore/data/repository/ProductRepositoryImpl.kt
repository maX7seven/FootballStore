package ru.footballstore.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import ru.footballstore.data.local.SavedProductDao
import ru.footballstore.data.local.SavedProductEntity
import ru.footballstore.data.mapper.toDomain
import ru.footballstore.data.remote.ProductApi
import ru.footballstore.domain.model.Product
import ru.footballstore.domain.repository.ProductRepository
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor(
    private val api: ProductApi,
    private val dao: SavedProductDao
) : ProductRepository {
    override suspend fun getProducts(): Result<List<Product>> = runCatching {
        api.getProducts().products.map { it.toDomain() }
    }

    override fun getSavedProducts(): Flow<List<Product>> =
        dao.observeAll().map { rows ->
            rows.map { Product(it.id, it.title, it.description, it.price, it.imageUrl) }
        }

    override suspend fun saveProduct(product: Product) {
        dao.insert(
            SavedProductEntity(
                product.id,
                product.title,
                product.description,
                product.price,
                product.imageUrl
            )
        )
    }

    override suspend fun removeProduct(productId: Int) = dao.delete(productId)
}

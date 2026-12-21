package ru.footballstore.domain.usecase

import ru.footballstore.domain.repository.ProductRepository
import javax.inject.Inject

class GetProductsUseCase @Inject constructor(private val repository: ProductRepository) {
    suspend operator fun invoke() = repository.getProducts()
}

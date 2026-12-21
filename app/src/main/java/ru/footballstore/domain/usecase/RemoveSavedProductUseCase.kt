package ru.footballstore.domain.usecase

import ru.footballstore.domain.repository.ProductRepository
import javax.inject.Inject

class RemoveSavedProductUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(productId: Int) = repository.removeProduct(productId)
}

package ru.footballstore.domain.usecase

import ru.footballstore.domain.repository.ProductRepository
import javax.inject.Inject

class ObserveSavedProductsUseCase @Inject constructor(private val repository: ProductRepository) {
    operator fun invoke() = repository.getSavedProducts()
}

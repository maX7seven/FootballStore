package ru.footballstore.domain.usecase

import ru.footballstore.domain.model.Product

object ProductSearch {
    fun filter(products: List<Product>, query: String): List<Product> {
        val normalized = query.trim()
        if (normalized.isEmpty()) return products
        return products.filter { it.title.contains(normalized, ignoreCase = true) }
    }
}

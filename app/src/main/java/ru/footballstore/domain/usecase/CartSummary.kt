package ru.footballstore.domain.usecase

import ru.footballstore.domain.model.Product

object CartSummary {
    fun itemCount(items: List<Product>): Int = items.size
    fun totalPrice(items: List<Product>): Double = items.sumOf { it.price }
}

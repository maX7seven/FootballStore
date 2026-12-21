package ru.footballstore.domain.usecase

import org.junit.Assert.assertEquals
import org.junit.Test
import ru.footballstore.domain.model.Product

class CartSummaryTest {
    @Test
    fun calculatesCartCountAndTotal() {
        val items = listOf(
            Product(1, "Ball A", "", 1000.0, ""),
            Product(2, "Ball B", "", 2500.0, ""),
            Product(1, "Ball A", "", 1000.0, "")
        )
        assertEquals(3, CartSummary.itemCount(items))
        assertEquals(4500.0, CartSummary.totalPrice(items), 0.0)
    }

    @Test
    fun emptyCartHasZeroTotal() {
        assertEquals(0.0, CartSummary.totalPrice(emptyList()), 0.0)
    }
}

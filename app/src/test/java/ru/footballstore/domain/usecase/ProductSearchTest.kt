package ru.footballstore.domain.usecase

import org.junit.Assert.assertEquals
import org.junit.Test
import ru.footballstore.domain.model.Product

class ProductSearchTest {
    private val products = listOf(
        Product(1, "Match Pro", "", 1000.0, ""),
        Product(2, "Training Classic", "", 2000.0, "")
    )

    @Test
    fun findsProductsIgnoringCase() {
        assertEquals(listOf(products[1]), ProductSearch.filter(products, "training"))
    }

    @Test
    fun blankQueryReturnsAllProducts() {
        assertEquals(products, ProductSearch.filter(products, "  "))
    }
}

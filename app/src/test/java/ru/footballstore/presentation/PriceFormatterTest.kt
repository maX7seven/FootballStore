package ru.footballstore.presentation

import org.junit.Assert.assertTrue
import org.junit.Test

class PriceFormatterTest {
    @Test
    fun formatsPriceWithCurrencySymbol() {
        val formatted = PriceFormatter.rubles(2500.0)
        assertTrue(formatted.contains("₽"))
        assertTrue(formatted.contains("2"))
    }
}

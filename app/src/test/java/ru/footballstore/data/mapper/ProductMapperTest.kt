package ru.footballstore.data.mapper

import org.junit.Assert.assertEquals
import org.junit.Test
import ru.footballstore.data.remote.ProductDto

class ProductMapperTest {
    @Test
    fun mapsRemoteDtoToDomainProduct() {
        val dto = ProductDto(
            id = 12,
            title = "Match Ball",
            description = "Size 5 football",
            price = 2990.0,
            thumbnail = "https://example.com/ball.jpg"
        )

        val product = dto.toDomain()

        assertEquals(12, product.id)
        assertEquals("Match Ball", product.title)
        assertEquals("Size 5 football", product.description)
        assertEquals(2990.0, product.price, 0.0)
        assertEquals("https://example.com/ball.jpg", product.imageUrl)
    }
}

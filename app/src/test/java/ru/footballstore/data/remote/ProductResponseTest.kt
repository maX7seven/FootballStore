package ru.footballstore.data.remote

import com.google.gson.Gson
import org.junit.Assert.assertEquals
import org.junit.Test

class ProductResponseTest {
    @Test
    fun parsesProductCatalogJson() {
        val json = """{
            "products": [{
                "id": 1,
                "title": "Training Football",
                "description": "Size 5 training ball",
                "price": 2190,
                "thumbnail": "https://example.com/football.jpg"
            }]
        }"""

        val response = Gson().fromJson(json, ProductResponse::class.java)

        assertEquals(1, response.products.size)
        assertEquals("Training Football", response.products.first().title)
        assertEquals(2190.0, response.products.first().price, 0.0)
    }
    
    @Test
    fun parsesEmptyCatalog() {
        val response = Gson().fromJson("""{"products": []}""", ProductResponse::class.java)
        assertEquals(0, response.products.size)
    }
}


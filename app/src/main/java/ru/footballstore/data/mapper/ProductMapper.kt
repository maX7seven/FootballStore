package ru.footballstore.data.mapper

import ru.footballstore.data.remote.ProductDto
import ru.footballstore.domain.model.Product

fun ProductDto.toDomain(): Product = Product(
    id = id,
    title = title,
    description = description,
    price = price,
    imageUrl = thumbnail
)

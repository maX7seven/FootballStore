package ru.footballstore.presentation

import java.text.NumberFormat
import java.util.Locale

object PriceFormatter {
    fun rubles(value: Double): String =
        NumberFormat.getNumberInstance(Locale("ru", "RU")).apply {
            maximumFractionDigits = 0
            minimumFractionDigits = 0
        }.format(value) + " ₽"
}

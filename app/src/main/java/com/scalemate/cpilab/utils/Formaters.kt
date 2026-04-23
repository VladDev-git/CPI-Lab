package com.scalemate.cpilab.utils

fun Double.format(): String {
    return String.format("%.2f", this)
}

fun Double.formatCurrency(currency: String): String {

    val symbol = when (currency) {
        "USD" -> "$"
        "EUR" -> "€"
        "UAH" -> "₴"
        else -> currency
    }

    return "$symbol${"%.2f".format(this)}"
}
package com.bp3.money_tracking.utils

import java.text.NumberFormat
import java.util.Locale

fun currencyFormatter(amount: Number): String {
    val formatter = NumberFormat.getCurrencyInstance(Locale("in", "ID"))
    formatter.maximumFractionDigits = 0
    return formatter.format(amount.toLong()).replace("Rp", "Rp. ")
}


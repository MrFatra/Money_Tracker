package com.bp3.money_tracking.utils

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun parseDateToMillis(dateString: String): Long? {
    return try {
        val formatter = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        formatter.parse(dateString)?.time
    } catch (e: Exception) {
        null
    }
}

fun formatMillisToDateReadable(millis: Long): String {
    val formatter = SimpleDateFormat("d MMM yyyy", Locale("id", "ID"))
    return formatter.format(Date(millis))
}

fun formatMillisToDateForm(millis: Long): String {
    val formatter = SimpleDateFormat("dd/MM/yyyy", Locale("id", "ID"))
    return formatter.format(Date(millis))
}
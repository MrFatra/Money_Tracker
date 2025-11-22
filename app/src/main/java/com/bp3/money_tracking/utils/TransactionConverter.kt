package com.bp3.money_tracking.utils

import androidx.room.TypeConverter
import com.bp3.money_tracking.model.TransactionType

class Converters {
    @TypeConverter
    fun fromTransactionType(value: TransactionType): String = value.name

    @TypeConverter
    fun toTransactionType(value: String): TransactionType = TransactionType.valueOf(value)
}

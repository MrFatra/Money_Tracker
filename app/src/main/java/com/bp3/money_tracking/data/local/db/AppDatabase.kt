package com.bp3.money_tracking.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.bp3.money_tracking.data.local.dao.CategoryDao
import com.bp3.money_tracking.data.local.dao.TransactionDao
import com.bp3.money_tracking.data.local.dao.WalletDao
import com.bp3.money_tracking.data.local.entity.CategoryEntity
import com.bp3.money_tracking.data.local.entity.TransactionEntity
import com.bp3.money_tracking.data.local.entity.WalletEntity
import com.bp3.money_tracking.utils.Converters

@Database(
    entities = [
        WalletEntity::class,
        CategoryEntity::class,
        TransactionEntity::class,
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun walletDao(): WalletDao
    abstract fun categoryDao(): CategoryDao
    abstract fun transactionDao(): TransactionDao
}
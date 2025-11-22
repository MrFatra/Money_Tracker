package com.bp3.money_tracking.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "wallets")
data class WalletEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String, // Nama dompet (Cash, Bank, Dana, dll.)
    val balance: Double = 0.0,
    val createdAt: Long = System.currentTimeMillis()
)
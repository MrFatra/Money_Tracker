package com.bp3.money_tracking.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.bp3.money_tracking.model.TransactionType

@Entity(
    tableName = "transactions",
    foreignKeys = [
        ForeignKey(
            entity = WalletEntity::class,
            parentColumns = ["id"],
            childColumns = ["walletId"],
            onDelete = ForeignKey.CASCADE   // Jika wallet dihapus, transaksinya ikut terhapus
        ),
        ForeignKey(
            entity = CategoryEntity::class,
            parentColumns = ["id"],
            childColumns = ["categoryId"],
            onDelete = ForeignKey.SET_NULL  // Jika kategori hilang, transaksi tetap ada
        )
    ],
    indices = [Index("walletId"), Index("categoryId")]
)
data class TransactionEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val walletId: Int,
    val categoryId: Int?,
    val title: String,
    val description: String, // Keterangan transaksi
    val amount: Double, // Nominal
    val type: TransactionType, // "income" atau "expense"
    val date: Long, // Tanggal transaksi (timestamp)
    val createdAt: Long = System.currentTimeMillis()
)


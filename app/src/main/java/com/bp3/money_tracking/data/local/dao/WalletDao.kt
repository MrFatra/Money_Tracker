package com.bp3.money_tracking.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.bp3.money_tracking.data.local.entity.WalletEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface WalletDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(wallet: WalletEntity)

    @Update
    suspend fun update(wallet: WalletEntity)

    @Delete
    suspend fun delete(wallet: WalletEntity)

    @Query("SELECT * FROM wallets ORDER BY createdAt DESC")
    fun getAll(): Flow<List<WalletEntity>>

    @Query("SELECT * FROM wallets WHERE id = :walletId LIMIT 1")
    fun getById(walletId: Int): Flow<WalletEntity?>

    @Query("UPDATE wallets SET balance = balance + :amount WHERE id = :walletId")
    suspend fun increaseBalance(walletId: Int, amount: Double)

    @Query("UPDATE wallets SET balance = balance - :amount WHERE id = :walletId")
    suspend fun decreaseBalance(walletId: Int, amount: Double)
}
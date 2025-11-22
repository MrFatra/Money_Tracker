package com.bp3.money_tracking.repositories

import com.bp3.money_tracking.data.local.dao.WalletDao
import com.bp3.money_tracking.data.local.entity.WalletEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class WalletRepository @Inject constructor(
    private val walletDao: WalletDao
) {
    fun getAllWallets(): Flow<List<WalletEntity>> = walletDao.getAll()

    fun getWalletById(walletId: Int) = walletDao.getById(walletId)

    suspend fun insertWallet(wallet: WalletEntity) = walletDao.insert(wallet)

    suspend fun updateWallet(wallet: WalletEntity) = walletDao.update(wallet)

    suspend fun deleteWallet(wallet: WalletEntity) = walletDao.delete(wallet)

    suspend fun increaseBalance(walletId: Int, amount: Double) = walletDao.increaseBalance(walletId, amount)

    suspend fun decreaseBalance(walletId: Int, amount: Double) = walletDao.decreaseBalance(walletId, amount)
}
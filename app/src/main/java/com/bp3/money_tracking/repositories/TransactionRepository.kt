package com.bp3.money_tracking.repositories

import com.bp3.money_tracking.data.local.dao.TransactionDao
import com.bp3.money_tracking.data.local.dao.WalletDao
import com.bp3.money_tracking.data.local.entity.TransactionEntity
import com.bp3.money_tracking.model.TransactionType
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TransactionRepository @Inject constructor(
    private val transactionDao: TransactionDao,
    private val walletDao: WalletDao
) {
    fun getAllTransactions(): Flow<List<TransactionEntity>> = transactionDao.getAll()

    fun getTransactionsByWallet(walletId: Int): Flow<List<TransactionEntity>> = transactionDao.getByWallet(walletId)

    suspend fun getTransactionById(id: Int): TransactionEntity? = transactionDao.getById(id)

    fun sumByType(type: TransactionType): Flow<Double?> = transactionDao.sumByType(type)

    fun getTransactionsByDateRange(startDate: Long, endDate: Long): Flow<List<TransactionEntity>> =
        transactionDao.getByDateRange(startDate, endDate)

    suspend fun insertTransaction(tx: TransactionEntity) {
        transactionDao.insert(tx)
        // update wallet balance
        if (tx.type == TransactionType.INCOME) {
            walletDao.increaseBalance(tx.walletId, tx.amount)
        } else {
            walletDao.decreaseBalance(tx.walletId, tx.amount)
        }
    }

    suspend fun updateTransaction(updatedTx: TransactionEntity) {
        // ambil versi lama supaya bisa koreksi saldo
        val old = transactionDao.getById(updatedTx.id)
        if (old == null) {
            // jika tidak ditemukan, cukup lakukan update biasa
            transactionDao.update(updatedTx)
            return
        }

        // revert efek transaksi lama
        if (old.type == TransactionType.INCOME) {
            walletDao.decreaseBalance(old.walletId, old.amount)
        } else {
            walletDao.increaseBalance(old.walletId, old.amount)
        }

        // apply perubahan wallet jika walletId juga berubah
        // (rekomendasi: lakukan update pada wallet terkait lalu apply updatedTx)
        transactionDao.update(updatedTx)

        // apply efek transaksi baru
        if (updatedTx.type == TransactionType.INCOME) {
            walletDao.increaseBalance(updatedTx.walletId, updatedTx.amount)
        } else {
            walletDao.decreaseBalance(updatedTx.walletId, updatedTx.amount)
        }
    }

    suspend fun deleteTransaction(tx: TransactionEntity) {
        // hapus transaksi dan kembalikan saldo sesuai jenisnya
        transactionDao.delete(tx)
        if (tx.type == TransactionType.INCOME) {
            // hapus income → kurangi saldo
            walletDao.decreaseBalance(tx.walletId, tx.amount)
        } else {
            // hapus expense → kembalikan saldo
            walletDao.increaseBalance(tx.walletId, tx.amount)
        }
    }
}
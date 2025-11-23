package com.bp3.money_tracking.presentations.transaction

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bp3.money_tracking.data.local.entity.TransactionEntity
import com.bp3.money_tracking.repositories.TransactionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TransactionViewModel @Inject constructor(
    private val transactionRepository: TransactionRepository,
) : ViewModel() {

    private val _transactions = MutableStateFlow<List<TransactionEntity>>(emptyList())
    val transactions: StateFlow<List<TransactionEntity>> = _transactions

    private val _transactionDetail = MutableStateFlow<TransactionEntity?>(null)
    val transactionDetail: StateFlow<TransactionEntity?> = _transactionDetail

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    init {
        loadAllTransactions()
    }

    private fun loadAllTransactions() = viewModelScope.launch {
        _isLoading.value = true
        transactionRepository.getAllTransactions().collectLatest {
            _transactions.value = it
            _isLoading.value = false
        }
    }

    fun loadTransactionById(id: Int) = viewModelScope.launch {
        _isLoading.value = true
        val tx = transactionRepository.getTransactionById(id)
        _transactionDetail.value = tx
        _isLoading.value = false
    }

    fun loadByWallet(walletId: Int) = viewModelScope.launch {
        _isLoading.value = true
        transactionRepository.getTransactionsByWallet(walletId).collectLatest {
            _transactions.value = it
            _isLoading.value = false
        }
    }

    fun loadByDate(start: Long, end: Long) = viewModelScope.launch {
        _isLoading.value = true
        transactionRepository.getTransactionsByDateRange(start, end).collectLatest {
            _transactions.value = it
            _isLoading.value = false
        }
    }

    fun addTransaction(tx: TransactionEntity) = viewModelScope.launch {
        transactionRepository.insertTransaction(tx)
    }

    fun updateTransaction(tx: TransactionEntity) = viewModelScope.launch {
        transactionRepository.updateTransaction(tx)
    }

    fun deleteTransaction(tx: TransactionEntity) = viewModelScope.launch {
        transactionRepository.deleteTransaction(tx)
    }
    
    fun clearTransactions() {
        _transactions.value = emptyList()
    }
}
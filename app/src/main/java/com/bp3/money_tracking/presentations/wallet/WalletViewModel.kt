package com.bp3.money_tracking.presentations.wallet

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bp3.money_tracking.data.local.entity.WalletEntity
import com.bp3.money_tracking.repositories.WalletRepository
import com.bp3.money_tracking.data.store.SelectedWalletRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WalletViewModel @Inject constructor(
    private val walletRepository: WalletRepository,
    private val pref: SelectedWalletRepository
) : ViewModel() {

    // State daftar dompet
    private val _wallets = MutableStateFlow<List<WalletEntity>>(emptyList())
    val wallets: StateFlow<List<WalletEntity>> = _wallets

    // Wallet yang sedang dipilih
    private val _selectedWallet = MutableStateFlow<WalletEntity?>(null)
    val selectedWallet: StateFlow<WalletEntity?> = _selectedWallet

    // Loading indicator untuk UI
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading


    init {
        observeSelectedWallet()
        loadWallets()
    }

    private fun observeSelectedWallet() = viewModelScope.launch {
        pref.selectedWalletId.collectLatest { id ->
            val wallet = _wallets.value.find { it.id == id }
            _selectedWallet.value = wallet
        }
    }

    private fun loadWallets() = viewModelScope.launch {
        _isLoading.value = true
        walletRepository.getAllWallets().collectLatest { result ->
            _wallets.value = result

            // Jika belum ada selected wallet, pilih wallet pertama otomatis
            if (_selectedWallet.value == null && result.isNotEmpty()) {
                _selectedWallet.value = result.first()
            }

            _isLoading.value = false
        }
    }

    // 👉 function untuk mengubah wallet aktif
    fun setSelectedWallet(wallet: WalletEntity) = viewModelScope.launch {
        _selectedWallet.value = wallet
        pref.setSelectedWalletId(wallet.id)
    }

    fun addWallet(wallet: WalletEntity) = viewModelScope.launch {
        walletRepository.insertWallet(wallet)
    }

    fun updateWallet(wallet: WalletEntity) = viewModelScope.launch {
        walletRepository.updateWallet(wallet)
    }

    fun deleteWallet(wallet: WalletEntity) = viewModelScope.launch {
        walletRepository.deleteWallet(wallet)
    }
}
package com.bp3.money_tracking.screens

import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.bp3.money_tracking.components.LargeText
import com.bp3.money_tracking.components.TransactionHistoryCard
import com.bp3.money_tracking.model.TransactionType
import com.bp3.money_tracking.presentations.transaction.TransactionViewModel
import com.bp3.money_tracking.presentations.wallet.WalletViewModel
import com.bp3.money_tracking.ui.theme.Dimens
import com.bp3.money_tracking.utils.currencyFormatter
import com.bp3.money_tracking.utils.formatMillisToDateReadable

@Composable
fun HomeScreen(
    navController: NavController,
    transactionViewModel: TransactionViewModel = hiltViewModel(),
    walletViewModel: WalletViewModel = hiltViewModel()
) {
    val selectedWallet by walletViewModel.selectedWallet.collectAsState()

    LaunchedEffect(selectedWallet) {
        selectedWallet?.let {
            transactionViewModel.loadByWallet(it.id)
        } ?: transactionViewModel.clearTransactions()
    }

    val transactions = transactionViewModel.transactions.collectAsState().value

    LazyColumn(
        modifier = Modifier.padding(horizontal = Dimens.S15),
        verticalArrangement = Arrangement.spacedBy(Dimens.S15)
    ) {
        item {
            Spacer(modifier = Modifier.height(Dimens.S20))
            LargeText("Transaksi Terbaru")
        }

        items(transactions.size) { index ->
            val transaction = transactions[index]
            Log.d("transaction wallet id", "Transaction wallet id: ${transaction.walletId}")
            Log.d("selected wallet id", "selected wallet id: ${selectedWallet?.id}")
            Box(
                modifier = Modifier.clickable {
                    navController.navigate("edit_transaction/${transaction.id}")
                }
            ) {

                TransactionHistoryCard(
                    amount = currencyFormatter(transaction.amount),
                    date = formatMillisToDateReadable(transaction.date),
                    title = transaction.title,
                    subtitle = transaction.description,
                    isIncome = transaction.type == TransactionType.INCOME,
                )
            }
        }
    }
}
package com.bp3.money_tracking.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.bp3.money_tracking.components.LargeText
import com.bp3.money_tracking.components.SummaryStatusCard
import com.bp3.money_tracking.components.TransactionHistoryCard
import com.bp3.money_tracking.components.TransactionSummaryCard
import com.bp3.money_tracking.components.TransactionSummaryType
import com.bp3.money_tracking.model.TransactionType
import com.bp3.money_tracking.presentations.transaction.TransactionViewModel
import com.bp3.money_tracking.ui.theme.Dimens
import androidx.compose.runtime.getValue
import com.bp3.money_tracking.presentations.wallet.WalletViewModel

@Composable
fun FinanceSummaryScreen(
    transactionViewModel: TransactionViewModel = hiltViewModel(),
    walletViewModel: WalletViewModel = hiltViewModel()
) {

    val income by transactionViewModel.sumIncome.collectAsState()
    val expense by transactionViewModel.sumExpense.collectAsState()

    val selectedWallet by walletViewModel.selectedWallet.collectAsState()

    Column(
        verticalArrangement = Arrangement.spacedBy(Dimens.S15),
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = Dimens.S15)
    ) {
        Spacer(modifier = Modifier.height(Dimens.S20))

        TransactionSummaryCard(
            title = "Total Pemasukan",
            amount = income,
            type = TransactionSummaryType.INCOME
        )

        TransactionSummaryCard(
            title = "Total Pengeluaran",
            amount = expense,
            type = TransactionSummaryType.EXPENSE
        )

        TransactionSummaryCard(
            title = "Saldo Akhir",
            amount = selectedWallet?.balance ?: 0.0,
            type = TransactionSummaryType.BALANCE
        )

        SummaryStatusCard(income, expense)
    }
}
package com.bp3.money_tracking.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.bp3.money_tracking.components.LargeText
import com.bp3.money_tracking.components.SummaryStatusCard
import com.bp3.money_tracking.components.TransactionHistoryCard
import com.bp3.money_tracking.components.TransactionSummaryCard
import com.bp3.money_tracking.components.TransactionSummaryType
import com.bp3.money_tracking.ui.theme.Dimens

@Composable
fun FinanceSummaryScreen() {
    Column(
        verticalArrangement = Arrangement.spacedBy(Dimens.S15),
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = Dimens.S15)
    ) {
        Spacer(modifier = Modifier.height(Dimens.S20))

        TransactionSummaryCard(
            title = "Total Pemasukan",
            amount = 18000000,
            type = TransactionSummaryType.INCOME
        )

        TransactionSummaryCard(
            title = "Total Pengeluaran",
            amount = 18000000,
            type = TransactionSummaryType.EXPENSE
        )

        TransactionSummaryCard(
            title = "Saldo Akhir",
            amount = 18000000,
            type = TransactionSummaryType.BALANCE
        )

        SummaryStatusCard()
    }
}
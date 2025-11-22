package com.bp3.money_tracking.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.bp3.money_tracking.components.LargeText
import com.bp3.money_tracking.components.TransactionHistoryCard
import com.bp3.money_tracking.model.TransactionType
import com.bp3.money_tracking.presentations.transaction.TransactionViewModel
import com.bp3.money_tracking.routes.Route
import com.bp3.money_tracking.ui.theme.Dimens
import com.bp3.money_tracking.utils.currencyFormatter
import com.bp3.money_tracking.utils.formatMillisToDate

@Composable
fun HomeScreen(
    navController: NavController,
    transactionViewModel: TransactionViewModel = hiltViewModel()
) {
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
            Box(
                modifier = Modifier.clickable {
                    navController.navigate("edit_transaction/${transactions[index].id}")
                }
            ) {
                TransactionHistoryCard(
                    amount = currencyFormatter(transactions[index].amount),
                    date = formatMillisToDate(transactions[index].date),
                    title = transactions[index].title,
                    subtitle = transactions[index].description,
                    isIncome = transactions[index].type == TransactionType.INCOME,
                )
            }
        }
    }
}
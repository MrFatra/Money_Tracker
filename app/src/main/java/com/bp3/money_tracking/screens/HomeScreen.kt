package com.bp3.money_tracking.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.bp3.money_tracking.components.LargeText
import com.bp3.money_tracking.components.TransactionHistoryCard
import com.bp3.money_tracking.routes.Route
import com.bp3.money_tracking.ui.theme.Dimens

@Composable
fun HomeScreen(navController: NavController) {
    Column(
        verticalArrangement = Arrangement.spacedBy(Dimens.S15),
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = Dimens.S15)
    ) {
        Spacer(modifier = Modifier.height(Dimens.S20))

        LargeText("Transaksi Terbaru")

        Box(
            modifier = Modifier.clickable
            {
                navController.navigate(Route.EDIT_TRANSACTION)
            }) {
            TransactionHistoryCard(
                amount = "+Rp. 8.000.000",
                date = "1 Nov 2025",
                title = "Gaji Bulanan",
                subtitle = "Gaji Bulan Oktober",
                isIncome = true,
            )
        }
    }
}
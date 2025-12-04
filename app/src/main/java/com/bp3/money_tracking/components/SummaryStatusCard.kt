package com.bp3.money_tracking.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.bp3.money_tracking.ui.theme.Dimens
import com.bp3.money_tracking.ui.theme.border
import com.bp3.money_tracking.ui.theme.error900
import com.bp3.money_tracking.ui.theme.success900
import com.bp3.money_tracking.ui.theme.surface
import com.bp3.money_tracking.ui.theme.textForeground
import com.bp3.money_tracking.utils.currencyFormatter

@Composable
fun SummaryStatusCard(income: Double, expense: Double) {

    val diff = income - expense
    val statusColor = if (diff > 0) success900 else error900
    val statusText = if (diff > 0) "Surplus" else "Defisit"

    Box(
        modifier = Modifier
            .background(surface)
            .border(
                border = BorderStroke(2.dp, border),
                shape = RoundedCornerShape(Dimens.S15)
            )
            .padding(horizontal = Dimens.S20, vertical = Dimens.S15)
    ) {
        Column {
            LargeText("Ringkasan")

            Spacer(modifier = Modifier.height(Dimens.S24))

            Row(
                horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()
            ) {
                MediumText("Selisih")
                SmallText(currencyFormatter(income - expense), color = statusColor)

            }

            Spacer(modifier = Modifier.height(Dimens.S10))

            Box(

                modifier = Modifier
                    .height(Dimens.S1)
                    .background(textForeground)
                    .fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(Dimens.S10))

            Row(
                horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()
            ) {
                MediumText("Status")
                SmallText(statusText, color = statusColor)
            }
        }
    }
}
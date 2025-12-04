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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.bp3.money_tracking.R
import com.bp3.money_tracking.ui.theme.Dimens
import com.bp3.money_tracking.ui.theme.Money_TrackingTheme
import com.bp3.money_tracking.ui.theme.error50
import com.bp3.money_tracking.ui.theme.error500
import com.bp3.money_tracking.ui.theme.error900
import com.bp3.money_tracking.ui.theme.info50
import com.bp3.money_tracking.ui.theme.info500
import com.bp3.money_tracking.ui.theme.info900
import com.bp3.money_tracking.ui.theme.success50
import com.bp3.money_tracking.ui.theme.success500
import com.bp3.money_tracking.ui.theme.success900
import com.bp3.money_tracking.utils.currencyFormatter

enum class TransactionSummaryType {
    INCOME, EXPENSE, BALANCE
}

@Composable
fun TransactionSummaryCard(
    title: String, amount: Double, type: TransactionSummaryType
) {
    Money_TrackingTheme(MaterialTheme.colorScheme.primary) {

        val backgroundColor = when (type) {
            TransactionSummaryType.INCOME -> success50
            TransactionSummaryType.EXPENSE -> error50
            TransactionSummaryType.BALANCE -> info50
        }

        val borderColor = when (type) {
            TransactionSummaryType.INCOME -> success500
            TransactionSummaryType.EXPENSE -> error500
            TransactionSummaryType.BALANCE -> info500
        }

        val textColor = when (type) {
            TransactionSummaryType.INCOME -> success900
            TransactionSummaryType.EXPENSE -> error900
            TransactionSummaryType.BALANCE -> info900
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(Dimens.S15))
                .background(backgroundColor)
                .border(
                    BorderStroke(2.dp, borderColor), shape = RoundedCornerShape(Dimens.S15)
                )
                .padding(horizontal = Dimens.S20, vertical = Dimens.S15)
        ) {

            Column(modifier = Modifier.fillMaxWidth()) {

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(Dimens.S15)
                ) {
                    Icon(
                        painter = painterResource(id = when (type) {
                            TransactionSummaryType.INCOME -> R.drawable.ic_trending_up
                            TransactionSummaryType.EXPENSE -> R.drawable.ic_trending_down
                            TransactionSummaryType.BALANCE -> R.drawable.ic_wallet
                        }),
                        contentDescription = title,
                        tint = Color(0xFFFFFFFF),
                        modifier = Modifier
                            .size(35.dp)
                            .background(
                                color = when (type) {
                                    TransactionSummaryType.INCOME -> success500
                                    TransactionSummaryType.EXPENSE -> error500
                                    TransactionSummaryType.BALANCE -> info500
                                },
                                shape = RoundedCornerShape(Dimens.S8),
                            )
                            .padding(Dimens.S8),
                    )
                    LargeText(title, color = textColor)
                }

                Spacer(modifier = Modifier.height(Dimens.S15))

                LargeText(currencyFormatter(amount), color = textColor)
            }
        }
    }
}

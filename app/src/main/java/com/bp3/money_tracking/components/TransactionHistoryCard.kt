package com.bp3.money_tracking.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.bp3.money_tracking.ui.theme.Dimens
import com.bp3.money_tracking.ui.theme.Money_TrackingTheme
import com.bp3.money_tracking.ui.theme.error50
import com.bp3.money_tracking.ui.theme.error500
import com.bp3.money_tracking.ui.theme.error900
import com.bp3.money_tracking.ui.theme.success50
import com.bp3.money_tracking.ui.theme.success500
import com.bp3.money_tracking.ui.theme.textForeground

//@Preview(showBackground = true, showSystemUi = true, device = "spec:width=411dp,height=891dp")
//@Composable
//fun TransactionHistoryCardTest() {
//    TransactionHistoryCardPreview(
//        title = "Gaji Bulanan",
//        subtitle = "Gaji Bulanan makan itu makan ini semua nya dibeli pokonyamah budget 20.000.000",
//        date = "1 Nov 2025",
//        amount = "+Rp 8.000.000"
//    )
//}

@Composable
fun TransactionHistoryCard(
    title: String,
    subtitle: String,
    date: String,
    amount: String,
    isIncome: Boolean = false
) {
    Money_TrackingTheme(MaterialTheme.colorScheme.primary) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(Dimens.S15))
                .background(color = if (isIncome) success50 else error50)
                .border(
                    border = BorderStroke(2.dp, if (isIncome) success500 else error500),
                    shape = RoundedCornerShape(Dimens.S15)
                )
                .padding(horizontal = Dimens.S20, vertical = Dimens.S15)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(Dimens.S15)
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(Dimens.S15),
                    modifier = Modifier.weight(1f)
                ) {
                    LargeText(title)
                    Text(
                        subtitle,
                        color = textForeground,
                        maxLines = 3,
                        overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                    )
                    Text(
                        date,
                        style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium)
                    )
                }
                Text(
                    amount,
                    color = if (isIncome) success500 else error900,
                    style = MaterialTheme.typography.titleLarge
                )
            }
        }
    }
}

package com.bp3.money_tracking.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Wallet
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import com.bp3.money_tracking.ui.theme.Dimens
import com.bp3.money_tracking.ui.theme.surface

@Composable
fun ListTile(
    title: String,
    subtitle: String? = null,
    isSelected: Boolean = false,
    onClick: () -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .clickable() { onClick() }
            .padding(horizontal = Dimens.S16, vertical = Dimens.S5)
            .clip(
                shape = RoundedCornerShape(Dimens.S8),
            )
            .background(MaterialTheme.colorScheme.secondary)
    ) {

        Spacer(modifier = Modifier.width(Dimens.S10))

        // Icon dompet
        Icon(
            imageVector = Icons.Default.Wallet,
            contentDescription = null,
            tint = surface,
        )

        Spacer(modifier = Modifier.width(Dimens.S16))

        Column(modifier = Modifier.weight(1f).padding(vertical = Dimens.S10)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = surface
            )
            if (subtitle != null) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = surface
                )
            }
        }

        // Tanda centang jika dipilih
        if (isSelected) {
            Icon(
                imageVector = Icons.Default.Check,
                contentDescription = "selected",
                tint = surface
            )
        }

        Spacer(modifier = Modifier.width(Dimens.S10))
    }
}

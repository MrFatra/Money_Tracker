package com.bp3.money_tracking.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.bp3.money_tracking.ui.theme.Dimens
import com.bp3.money_tracking.ui.theme.border

@Composable
fun TypeSelectorButton(
    label: String,
    selected: Boolean,
    modifier: Modifier = Modifier,
    activeColor: Color = Color.Black,
    onClick: () -> Unit,
    enabled: Boolean = true
) {
    Button(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(Dimens.S10),
        border = BorderStroke(if (!selected) Dimens.S2 else 0.dp, border),
        colors = ButtonDefaults.buttonColors(
            containerColor = if (selected) activeColor else Color.White,
            contentColor = if (selected) Color.White else Color.Black,
        ),
        enabled = enabled
    ) {
        Text(
            label,
            style = MaterialTheme.typography.labelMedium,
            color = if (selected) Color.White else Color.Black
        )
    }
}
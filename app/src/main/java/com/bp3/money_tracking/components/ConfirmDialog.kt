package com.bp3.money_tracking.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.bp3.money_tracking.ui.theme.Dimens
import com.bp3.money_tracking.ui.theme.border
import com.bp3.money_tracking.ui.theme.primary
import com.bp3.money_tracking.ui.theme.surface

@Composable
fun ConfirmDialog(
    title: String,
    message: String,
    shouldShowDialog: MutableState<Boolean>,
    onConfirm: () -> Unit?,
    confirmButtonColor: Color = MaterialTheme.colorScheme.secondary
) {
    if (shouldShowDialog.value) {
        AlertDialog(
            shape = RoundedCornerShape(Dimens.S20),
            containerColor = MaterialTheme.colorScheme.surface,
            onDismissRequest = {
                shouldShowDialog.value = false
            },
            text = {
                Column {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleLarge
                    )

                    Spacer(Modifier.height(Dimens.S10))

                    HorizontalDivider(thickness = Dimens.S1, color = border)

                    Spacer(Modifier.height(Dimens.S20))

                    Text(
                        text = message,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        shouldShowDialog.value = false
                        onConfirm()
                    },
                    shape = RoundedCornerShape(Dimens.S8),
                    colors = ButtonDefaults.buttonColors(containerColor = confirmButtonColor)
                ) {
                    Text(
                        text = "Ya",
                        color = surface
                    )
                }
            },
            dismissButton = {
                Button(
                    modifier = Modifier
                        .clip(RoundedCornerShape(Dimens.S12)),
                    onClick = {
                        shouldShowDialog.value = false
                        onConfirm()
                    },
                    shape = RoundedCornerShape(Dimens.S8),
                    border = BorderStroke(Dimens.S2, border),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Text(
                        text = "Tidak",
                    )
                }
            }
        )
    }
}
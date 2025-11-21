package com.bp3.money_tracking.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.bp3.money_tracking.ui.theme.text

@Composable
fun MediumText(label: String, color: Color = text) {
    Text(label, color = color, style = MaterialTheme.typography.titleMedium)
}
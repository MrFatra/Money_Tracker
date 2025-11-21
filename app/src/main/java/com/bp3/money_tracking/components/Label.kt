package com.bp3.money_tracking.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun LabelText(text: String) {
    Text(text, style = MaterialTheme.typography.labelLarge)
}
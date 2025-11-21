package com.bp3.money_tracking.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import com.bp3.money_tracking.ui.theme.Dimens
import com.bp3.money_tracking.ui.theme.textHeader
import com.bp3.money_tracking.utils.currencyFormatter

// OVERLOAD FUNC

@Composable
fun Header(title: String, subtitle: String) {
    BaseHeader(title, subtitle)
}

@Composable
fun Header(title: String, subtitle: Number) {
    BaseHeader(title, currencyFormatter(subtitle))
}


@Composable
fun BaseHeader(title: String, subtitle: String) {
    Box(
        contentAlignment = Alignment.CenterStart,
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight(0.25f)
            .clip(RoundedCornerShape(bottomEnd = 35.dp, bottomStart = 35.dp))
            .background(
                brush = Brush.linearGradient(
                    listOf(
                        MaterialTheme.colorScheme.primary,
                        MaterialTheme.colorScheme.secondary,

                        ),
                    start = Offset(0f, 0f),
                    end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY)
                )
            )
            .padding(horizontal = Dimens.S20)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(Dimens.S10)) {
            Text(title, color = textHeader, style = MaterialTheme.typography.headlineMedium,)
            Text(subtitle, color = textHeader, style = MaterialTheme.typography.headlineLarge)
        }
    }
}